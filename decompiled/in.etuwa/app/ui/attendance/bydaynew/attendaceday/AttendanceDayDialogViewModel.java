package in.etuwa.app.ui.attendance.bydaynew.attendaceday;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.attendance.AttendanceDayRequest;
import in.etuwa.app.data.model.attendance.AttendanceDayResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.AttendanceRepository;
import in.etuwa.app.utils.Resource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
import retrofit2.Response;

/* JADX INFO: compiled from: AttendanceDayDialogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class AttendanceDayDialogViewModel extends ViewModel implements KoinComponent {
    private final AttendanceRepository attendanceRepository;
    private MutableLiveData<Resource<AttendanceDayResponse>> attendanceResponse;
    private final CompositeDisposable compositeDisposable;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    public AttendanceDayDialogViewModel(AttendanceRepository attendanceRepository) {
        Intrinsics.checkNotNullParameter(attendanceRepository, "attendanceRepository");
        this.attendanceRepository = attendanceRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.attendanceResponse = new MutableLiveData<>();
        final AttendanceDayDialogViewModel attendanceDayDialogViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.attendance.bydaynew.attendaceday.AttendanceDayDialogViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = attendanceDayDialogViewModel;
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

    public final void getAttendanceByDay(String sem, String date) {
        Intrinsics.checkNotNullParameter(sem, "sem");
        Intrinsics.checkNotNullParameter(date, "date");
        final String str = "attendance_day_" + sem + "_" + date;
        String eTag = getPreference().getETag(str);
        SharedPrefManager preference = getPreference();
        String cache = preference.getCache(str);
        Object objFromJson = null;
        if (cache != null) {
            try {
                objFromJson = preference.getGson().fromJson(cache, (Class<Object>) AttendanceDayResponse.class);
            } catch (Exception unused) {
            }
        }
        final AttendanceDayResponse attendanceDayResponse = (AttendanceDayResponse) objFromJson;
        this.attendanceResponse.postValue(Resource.INSTANCE.loading(attendanceDayResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<AttendanceDayResponse>> singleObserveOn = this.attendanceRepository.getAttendanceByDayApiCall(eTag, new AttendanceDayRequest(sem, date)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<AttendanceDayResponse>, Unit> function1 = new Function1<Response<AttendanceDayResponse>, Unit>() { // from class: in.etuwa.app.ui.attendance.bydaynew.attendaceday.AttendanceDayDialogViewModel.getAttendanceByDay.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<AttendanceDayResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<AttendanceDayResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    AttendanceDayResponse attendanceDayResponseBody = response.body();
                    String str2 = response.headers().get("ETag");
                    if (str2 != null) {
                        AttendanceDayDialogViewModel.this.getPreference().saveETag(str, str2);
                    }
                    if (attendanceDayResponseBody != null) {
                        AttendanceDayDialogViewModel.this.getPreference().saveObjectCache(str, attendanceDayResponseBody);
                        AttendanceDayDialogViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.success(attendanceDayResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    AttendanceDayDialogViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (attendanceDayResponse != null) {
                    AttendanceDayDialogViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.success(attendanceDayResponse));
                } else {
                    AttendanceDayDialogViewModel.this.attendanceResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<AttendanceDayResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.attendance.bydaynew.attendaceday.AttendanceDayDialogViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceDayDialogViewModel.getAttendanceByDay$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.attendance.bydaynew.attendaceday.AttendanceDayDialogViewModel.getAttendanceByDay.2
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
                if (attendanceDayResponse != null) {
                    this.attendanceResponse.postValue(Resource.INSTANCE.success(attendanceDayResponse));
                } else {
                    this.attendanceResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.attendance.bydaynew.attendaceday.AttendanceDayDialogViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AttendanceDayDialogViewModel.getAttendanceByDay$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttendanceByDay$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttendanceByDay$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<AttendanceDayResponse>> getResponse() {
        return this.attendanceResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}