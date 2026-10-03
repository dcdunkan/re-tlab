package in.etuwa.app.ui.attendance.bysubject;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.Semester;
import in.etuwa.app.data.model.attendance.AttendanceNewResponse;
import in.etuwa.app.data.model.attendance.AttendanceRequest;
import in.etuwa.app.data.model.attendance.AttendanceRequestNew;
import in.etuwa.app.data.model.attendance.AttendanceResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.AttendanceRepository;
import in.etuwa.app.utils.AppConstant;
import in.etuwa.app.utils.Resource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
import retrofit2.Response;

/* JADX INFO: compiled from: AttendanceViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class AttendanceViewModel extends ViewModel implements KoinComponent {
    private MutableLiveData<Resource<AttendanceNewResponse>> attendanceCalResponse;
    private final AttendanceRepository attendanceRepository;
    private MutableLiveData<Resource<AttendanceResponse>> attendanceResponse;
    private final CompositeDisposable compositeDisposable;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private MutableLiveData<Resource<ArrayList<Semester>>> semResponse;

    public AttendanceViewModel(AttendanceRepository attendanceRepository) {
        Intrinsics.checkNotNullParameter(attendanceRepository, "attendanceRepository");
        this.attendanceRepository = attendanceRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.attendanceResponse = new MutableLiveData<>();
        this.semResponse = new MutableLiveData<>();
        this.attendanceCalResponse = new MutableLiveData<>();
        final AttendanceViewModel attendanceViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = attendanceViewModel;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = b;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(SharedPrefManager.class), qualifier2, function0);
            }
        });
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final void getSemester() {
        this.semResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ArrayList<Semester>> singleObserveOn = this.attendanceRepository.getSemestersApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ArrayList<Semester>, Unit> function1 = new Function1<ArrayList<Semester>, Unit>() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel.getSemester.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ArrayList<Semester> arrayList) {
                invoke2(arrayList);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ArrayList<Semester> arrayList) {
                AttendanceViewModel.this.semResponse.postValue(Resource.INSTANCE.success(arrayList));
            }
        };
        Consumer<? super ArrayList<Semester>> consumer = new Consumer() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceViewModel.getSemester$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel.getSemester.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                AttendanceViewModel.this.semResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel$$ExternalSyntheticLambda5
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceViewModel.getSemester$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSemester$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSemester$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ArrayList<Semester>>> getSemResponse() {
        return this.semResponse;
    }

    public final void getAttendance(String id) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(id, "id");
        final String str2 = "attendance_" + id;
        String eTag = getPreference().getETag(str2);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference = getPreference();
        String cache = preference.getCache(str2);
        if (cache != null) {
            try {
                objFromJson = preference.getGson().fromJson(cache, (Class<Object>) AttendanceResponse.class);
            } catch (Exception unused) {
            }
        }
        final AttendanceResponse attendanceResponse = (AttendanceResponse) objFromJson;
        this.attendanceResponse.postValue(Resource.INSTANCE.loading(attendanceResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<AttendanceResponse>> singleObserveOn = this.attendanceRepository.getAttendanceWithETag(str, new AttendanceRequest(id)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<AttendanceResponse>, Unit> function1 = new Function1<Response<AttendanceResponse>, Unit>() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel.getAttendance.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<AttendanceResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<AttendanceResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    AttendanceResponse attendanceResponseBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? attendanceResponseBody != null ? attendanceResponseBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        AttendanceViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (attendanceResponseBody != null) {
                        AttendanceViewModel.this.getPreference().saveObjectCache(str2, attendanceResponseBody);
                        AttendanceViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.success(attendanceResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    AttendanceViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (attendanceResponse != null) {
                    AttendanceViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.success(attendanceResponse));
                } else {
                    AttendanceViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<AttendanceResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceViewModel.getAttendance$lambda$3(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel.getAttendance.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                if (attendanceResponse != null) {
                    this.attendanceResponse.postValue(Resource.INSTANCE.success(attendanceResponse));
                } else {
                    this.attendanceResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceViewModel.getAttendance$lambda$4(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttendance$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttendance$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<AttendanceResponse>> getResponse() {
        return this.attendanceResponse;
    }

    public final void getAttendanceByDay(String sem, String year, String month) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(sem, "sem");
        Intrinsics.checkNotNullParameter(year, "year");
        Intrinsics.checkNotNullParameter(month, "month");
        final String str2 = "attendance_cal_" + sem + "_" + year + "_" + month;
        String eTag = getPreference().getETag(str2);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference = getPreference();
        String cache = preference.getCache(str2);
        if (cache != null) {
            try {
                objFromJson = preference.getGson().fromJson(cache, (Class<Object>) AttendanceNewResponse.class);
            } catch (Exception unused) {
            }
        }
        final AttendanceNewResponse attendanceNewResponse = (AttendanceNewResponse) objFromJson;
        this.attendanceCalResponse.postValue(Resource.INSTANCE.loading(attendanceNewResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<AttendanceNewResponse>> singleObserveOn = this.attendanceRepository.getAttendanceByDayNewApiCall(str, new AttendanceRequestNew(sem, year, month)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<AttendanceNewResponse>, Unit> function1 = new Function1<Response<AttendanceNewResponse>, Unit>() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel.getAttendanceByDay.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<AttendanceNewResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<AttendanceNewResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    AttendanceNewResponse attendanceNewResponseBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? attendanceNewResponseBody != null ? attendanceNewResponseBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        AttendanceViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (attendanceNewResponseBody != null) {
                        AttendanceViewModel.this.getPreference().saveObjectCache(str2, attendanceNewResponseBody);
                        AttendanceViewModel.this.attendanceCalResponse.postValue(Resource.INSTANCE.success(attendanceNewResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    AttendanceViewModel.this.attendanceCalResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (attendanceNewResponse != null) {
                    AttendanceViewModel.this.attendanceCalResponse.postValue(Resource.INSTANCE.success(attendanceNewResponse));
                } else {
                    AttendanceViewModel.this.attendanceCalResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<AttendanceNewResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceViewModel.getAttendanceByDay$lambda$6(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel.getAttendanceByDay.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                if (attendanceNewResponse != null) {
                    this.attendanceCalResponse.postValue(Resource.INSTANCE.success(attendanceNewResponse));
                } else {
                    this.attendanceCalResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.attendance.bysubject.AttendanceViewModel$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceViewModel.getAttendanceByDay$lambda$7(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttendanceByDay$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttendanceByDay$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<AttendanceNewResponse>> getCalendarResponse() {
        return this.attendanceCalResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}