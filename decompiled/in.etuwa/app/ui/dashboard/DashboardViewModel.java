package in.etuwa.app.ui.dashboard;

import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.itextpdf.io.font.constants.FontWeights;
import in.etuwa.app.data.model.Semester;
import in.etuwa.app.data.model.calendar.AttendanceDetails;
import in.etuwa.app.data.model.calendar.CalendarResponse;
import in.etuwa.app.data.model.dash.DashResponse;
import in.etuwa.app.data.model.dash.LibraryResponse;
import in.etuwa.app.data.model.dash.MaintenanceResponse;
import in.etuwa.app.data.model.dash.PendingSurvey;
import in.etuwa.app.data.model.main.CourseSurveyPending;
import in.etuwa.app.data.model.main.POSurveyPending;
import in.etuwa.app.data.model.main.SurveyMandatory;
import in.etuwa.app.data.model.main.SurveyPending;
import in.etuwa.app.data.model.noticeboard.NoticeResponse;
import in.etuwa.app.data.model.result.univ.UnivTotalResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.DashRepository;
import in.etuwa.app.ui.dashboard.dashtable.TimeTableMonthlyNewResponse;
import in.etuwa.app.utils.AppConstant;
import in.etuwa.app.utils.Resource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
import retrofit2.Response;

/* JADX INFO: compiled from: DashboardViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class DashboardViewModel extends ViewModel implements KoinComponent {
    private static final String CACHE_ATT_DETAILS = "cache_att_details";
    private static final String CACHE_CALENDAR_EVENTS = "cache_calendar_events";
    private static final String CACHE_COURSE_SURVEY_STATUS = "cache_course_survey_status";
    private static final String CACHE_LIBRARY = "cache_library";
    private static final String CACHE_MAINTENANCE = "cache_maintenance";
    private static final String CACHE_NOTICE = "cache_notice";
    private static final String CACHE_PENDING_SURVEY_STATUS = "cache_pending_survey_status";
    private static final String CACHE_PO_SURVEY_STATUS = "cache_po_survey_status";
    private static final String CACHE_RESULT_PREFIX = "cache_result_";
    private static final String CACHE_SURVEY_MANDATORY_STATUS = "cache_survey_mandatory_status";
    private static final String CACHE_SURVEY_STATUS = "cache_survey_status";
    private static final String CACHE_TIMETABLE_PREFIX = "cache_timetable_";
    private final MutableLiveData<Boolean> _isSetUpCalled;
    private final MutableLiveData<Resource<CalendarResponse>> calEventsResponse;
    private final CompositeDisposable compositeDisposable;
    private final MutableLiveData<Resource<CourseSurveyPending>> courseSurveyPendingResponse;
    private final MutableLiveData<Resource<AttendanceDetails>> dashAttResponse;
    private final DashRepository dashRepository;
    private final MutableLiveData<Resource<DashResponse>> dashResponse;
    private boolean isLoadingDashboard;
    private final LiveData<Boolean> isSetUpCalled;
    private MutableLiveData<Resource<LibraryResponse>> libraryResponse;
    private final MutableLiveData<Resource<MaintenanceResponse>> maintenanceResponse;
    private MutableLiveData<Resource<NoticeResponse>> noticeResponse;
    private final MutableLiveData<Resource<POSurveyPending>> poSurveyPendingResponse;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private MutableLiveData<Resource<UnivTotalResponse>> resultResponse;
    private final MutableLiveData<Resource<ArrayList<Semester>>> semResponse;
    private final MutableLiveData<Resource<SurveyMandatory>> surveyMandatoryResponse;
    private final MutableLiveData<Resource<SurveyPending>> surveyPendingResponse;
    private final MutableLiveData<Resource<PendingSurvey>> surveyResponse;
    private MutableLiveData<Resource<TimeTableMonthlyNewResponse>> tableNewResponse;

    public DashboardViewModel(DashRepository dashRepository) {
        Intrinsics.checkNotNullParameter(dashRepository, "dashRepository");
        this.dashRepository = dashRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.dashResponse = new MutableLiveData<>();
        this.dashAttResponse = new MutableLiveData<>();
        final DashboardViewModel dashboardViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = dashboardViewModel;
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
        this.noticeResponse = new MutableLiveData<>();
        this.libraryResponse = new MutableLiveData<>();
        this.tableNewResponse = new MutableLiveData<>();
        this.maintenanceResponse = new MutableLiveData<>();
        this.surveyResponse = new MutableLiveData<>();
        this.surveyPendingResponse = new MutableLiveData<>();
        this.poSurveyPendingResponse = new MutableLiveData<>();
        this.courseSurveyPendingResponse = new MutableLiveData<>();
        this.surveyMandatoryResponse = new MutableLiveData<>();
        this.calEventsResponse = new MutableLiveData<>();
        this.semResponse = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>(false);
        this._isSetUpCalled = mutableLiveData;
        this.isSetUpCalled = mutableLiveData;
        this.resultResponse = new MutableLiveData<>();
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final LiveData<Boolean> isSetUpCalled() {
        return this.isSetUpCalled;
    }

    public final void markSetUpCalled() {
        this._isSetUpCalled.setValue(true);
    }

    public final void markSetUpNotCalled() {
        this._isSetUpCalled.setValue(false);
    }

    public static /* synthetic */ void getNotice$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getNotice(z);
    }

    public final void getNotice(boolean forceRefresh) {
        String str;
        Object objFromJson;
        String strReplace$default;
        String strReplace$default2;
        String eTag = getPreference().getETag(CACHE_NOTICE);
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference = getPreference();
        String cache = preference.getCache(CACHE_NOTICE);
        if (cache == null) {
            objFromJson = null;
        } else {
            try {
                objFromJson = preference.getGson().fromJson(cache, (Class<Object>) NoticeResponse.class);
            } catch (Exception unused) {
                objFromJson = null;
            }
        }
        final NoticeResponse noticeResponse = (NoticeResponse) objFromJson;
        this.noticeResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<NoticeResponse>> singleObserveOn = this.dashRepository.getNoticeWithETag(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<NoticeResponse>, Unit> function1 = new Function1<Response<NoticeResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getNotice.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<NoticeResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<NoticeResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    NoticeResponse noticeResponseBody = response.body();
                    String str2 = response.headers().get("ETag");
                    String str3 = str2 == null ? noticeResponseBody != null ? noticeResponseBody.get_etag() : null : str2;
                    String strReplace$default3 = str3 != null ? StringsKt.replace$default(str3, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(DashboardViewModel.CACHE_NOTICE, strReplace$default3);
                    }
                    if (noticeResponseBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(DashboardViewModel.CACHE_NOTICE, noticeResponseBody);
                        DashboardViewModel.this.noticeResponse.postValue(Resource.INSTANCE.success(noticeResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.noticeResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (noticeResponse != null) {
                    DashboardViewModel.this.noticeResponse.postValue(Resource.INSTANCE.success(noticeResponse));
                } else {
                    DashboardViewModel.this.noticeResponse.postValue(Resource.INSTANCE.exception("No cache available"));
                }
            }
        };
        Consumer<? super Response<NoticeResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getNotice$lambda$1(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getNotice.2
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
                if (noticeResponse != null) {
                    this.noticeResponse.postValue(Resource.INSTANCE.success(noticeResponse));
                } else {
                    this.noticeResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getNotice$lambda$2(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNotice$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNotice$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<NoticeResponse>> getResponse2() {
        return this.noticeResponse;
    }

    public static /* synthetic */ void getAttDetails$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getAttDetails(z);
    }

    public final void getAttDetails(boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        SharedPrefManager preference = getPreference();
        final String str2 = CACHE_ATT_DETAILS;
        String eTag = preference.getETag(CACHE_ATT_DETAILS);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_ATT_DETAILS);
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) AttendanceDetails.class);
            } catch (Exception unused) {
            }
        }
        final AttendanceDetails attendanceDetails = (AttendanceDetails) objFromJson;
        this.dashAttResponse.postValue(Resource.INSTANCE.loading(attendanceDetails));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<AttendanceDetails>> singleObserveOn = this.dashRepository.getAttendanceDetails(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<AttendanceDetails>, Unit> function1 = new Function1<Response<AttendanceDetails>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getAttDetails.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<AttendanceDetails> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<AttendanceDetails> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    AttendanceDetails attendanceDetailsBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? attendanceDetailsBody != null ? attendanceDetailsBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (attendanceDetailsBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, attendanceDetailsBody);
                        DashboardViewModel.this.dashAttResponse.postValue(Resource.INSTANCE.success(attendanceDetailsBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.dashAttResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (attendanceDetails != null) {
                    DashboardViewModel.this.dashAttResponse.postValue(Resource.INSTANCE.success(attendanceDetails));
                } else {
                    DashboardViewModel.this.dashAttResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<AttendanceDetails>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getAttDetails$lambda$4(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getAttDetails.2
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
                if (attendanceDetails != null) {
                    this.dashAttResponse.postValue(Resource.INSTANCE.success(attendanceDetails));
                } else {
                    this.dashAttResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda11
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getAttDetails$lambda$5(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttDetails$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getAttDetails$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<AttendanceDetails>> getAttResponse() {
        return this.dashAttResponse;
    }

    public static /* synthetic */ void getTimeTableData$default(DashboardViewModel dashboardViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        dashboardViewModel.getTimeTableData(str, z);
    }

    public final void getTimeTableData(String date, boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(date, "date");
        Pair<String, String> weekRange = getWeekRange(date);
        final String str2 = "timetable_" + weekRange.component1() + "_to_" + weekRange.component2();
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
                objFromJson = preference.getGson().fromJson(cache, (Class<Object>) TimeTableMonthlyNewResponse.class);
            } catch (Exception unused) {
            }
        }
        final TimeTableMonthlyNewResponse timeTableMonthlyNewResponse = (TimeTableMonthlyNewResponse) objFromJson;
        this.tableNewResponse.postValue(Resource.INSTANCE.loading(timeTableMonthlyNewResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<TimeTableMonthlyNewResponse>> singleObserveOn = this.dashRepository.getTimeTableMonthlyApiCall(str, date).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<TimeTableMonthlyNewResponse>, Unit> function1 = new Function1<Response<TimeTableMonthlyNewResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getTimeTableData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<TimeTableMonthlyNewResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<TimeTableMonthlyNewResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    TimeTableMonthlyNewResponse timeTableMonthlyNewResponseBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? timeTableMonthlyNewResponseBody != null ? timeTableMonthlyNewResponseBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (timeTableMonthlyNewResponseBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, timeTableMonthlyNewResponseBody);
                        DashboardViewModel.this.tableNewResponse.postValue(Resource.INSTANCE.success(timeTableMonthlyNewResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.tableNewResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (timeTableMonthlyNewResponse != null) {
                    DashboardViewModel.this.tableNewResponse.postValue(Resource.INSTANCE.success(timeTableMonthlyNewResponse));
                } else {
                    DashboardViewModel.this.tableNewResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<TimeTableMonthlyNewResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda7
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getTimeTableData$lambda$7(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getTimeTableData.2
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
                if (timeTableMonthlyNewResponse != null) {
                    this.tableNewResponse.postValue(Resource.INSTANCE.success(timeTableMonthlyNewResponse));
                } else {
                    this.tableNewResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda8
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getTimeTableData$lambda$8(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTimeTableData$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getTimeTableData$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<TimeTableMonthlyNewResponse>> getResponse() {
        return this.tableNewResponse;
    }

    public static /* synthetic */ void getDashData$default(DashboardViewModel dashboardViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        dashboardViewModel.getDashData(str, z);
    }

    public final void getDashData(String hostel, boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        final String str2 = "cache_dash";
        String eTag = getPreference().getETag("cache_dash");
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        final DashResponse dashCache = getPreference().getDashCache();
        this.dashResponse.postValue(Resource.INSTANCE.loading(dashCache));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<DashResponse>> singleObserveOn = this.dashRepository.getDashApiCall(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<DashResponse>, Unit> function1 = new Function1<Response<DashResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getDashData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<DashResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<DashResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    DashResponse dashResponseBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? dashResponseBody != null ? dashResponseBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (dashResponseBody != null) {
                        DashboardViewModel.this.getPreference().setDashCache(dashResponseBody);
                        DashboardViewModel.this.dashResponse.postValue(Resource.INSTANCE.success(dashResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.dashResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (dashCache != null) {
                    DashboardViewModel.this.dashResponse.postValue(Resource.INSTANCE.success(dashCache));
                } else {
                    DashboardViewModel.this.dashResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<DashResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda14
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getDashData$lambda$10(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getDashData.2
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
                if (dashCache != null) {
                    this.dashResponse.postValue(Resource.INSTANCE.success(dashCache));
                } else {
                    this.dashResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda15
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getDashData$lambda$11(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDashData$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDashData$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<DashResponse>> getDashResponse() {
        return this.dashResponse;
    }

    public final void storeUpdateResponse(String batchId, String semId, String semName, String hostelStatus, int hostel, String course, String img, boolean logout_status) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        Intrinsics.checkNotNullParameter(semId, "semId");
        Intrinsics.checkNotNullParameter(semName, "semName");
        Intrinsics.checkNotNullParameter(hostelStatus, "hostelStatus");
        Intrinsics.checkNotNullParameter(course, "course");
        Intrinsics.checkNotNullParameter(img, "img");
        this.dashRepository.setUpdatedValues(batchId, semId, semName, hostelStatus, hostel, course, img, logout_status);
    }

    public static /* synthetic */ void getLibrary$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getLibrary(z);
    }

    public final void getLibrary(boolean forceRefresh) {
        Object objFromJson;
        if (!forceRefresh && getPreference().is24HourCacheValid(CACHE_LIBRARY)) {
            SharedPrefManager preference = getPreference();
            String cache = preference.getCache(CACHE_LIBRARY);
            if (cache == null) {
                objFromJson = null;
            } else {
                try {
                    objFromJson = preference.getGson().fromJson(cache, (Class<Object>) LibraryResponse.class);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            LibraryResponse libraryResponse = (LibraryResponse) objFromJson;
            if (libraryResponse != null) {
                this.libraryResponse.postValue(Resource.INSTANCE.success(libraryResponse));
                return;
            }
        }
        this.libraryResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<LibraryResponse> singleObserveOn = this.dashRepository.getDigitalLibraryApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<LibraryResponse, Unit> function1 = new Function1<LibraryResponse, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getLibrary.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LibraryResponse libraryResponse2) {
                invoke2(libraryResponse2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(LibraryResponse libraryResponse2) {
                DashboardViewModel.this.getPreference().saveObjectCache(DashboardViewModel.CACHE_LIBRARY, libraryResponse2);
                DashboardViewModel.this.libraryResponse.postValue(Resource.INSTANCE.success(libraryResponse2));
            }
        };
        Consumer<? super LibraryResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda18
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getLibrary$lambda$12(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getLibrary.2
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
                DashboardViewModel.this.libraryResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda19
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getLibrary$lambda$13(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLibrary$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLibrary$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<LibraryResponse>> getLibraryResponse() {
        return this.libraryResponse;
    }

    public static /* synthetic */ void getMaintenance$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getMaintenance(z);
    }

    public final void getMaintenance(boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        SharedPrefManager preference = getPreference();
        final String str2 = CACHE_MAINTENANCE;
        String eTag = preference.getETag(CACHE_MAINTENANCE);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_MAINTENANCE);
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) MaintenanceResponse.class);
            } catch (Exception unused) {
            }
        }
        final MaintenanceResponse maintenanceResponse = (MaintenanceResponse) objFromJson;
        this.maintenanceResponse.postValue(Resource.INSTANCE.loading(maintenanceResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<MaintenanceResponse>> singleObserveOn = this.dashRepository.getMaintenanceUrl(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<MaintenanceResponse>, Unit> function1 = new Function1<Response<MaintenanceResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getMaintenance.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<MaintenanceResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<MaintenanceResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    MaintenanceResponse maintenanceResponseBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? maintenanceResponseBody != null ? maintenanceResponseBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (maintenanceResponseBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, maintenanceResponseBody);
                        DashboardViewModel.this.maintenanceResponse.postValue(Resource.INSTANCE.success(maintenanceResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.maintenanceResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (maintenanceResponse != null) {
                    DashboardViewModel.this.maintenanceResponse.postValue(Resource.INSTANCE.success(maintenanceResponse));
                } else {
                    DashboardViewModel.this.maintenanceResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<MaintenanceResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda5
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getMaintenance$lambda$15(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getMaintenance.2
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
                if (maintenanceResponse != null) {
                    this.maintenanceResponse.postValue(Resource.INSTANCE.success(maintenanceResponse));
                } else {
                    this.maintenanceResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda6
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getMaintenance$lambda$16(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMaintenance$lambda$15(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getMaintenance$lambda$16(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<MaintenanceResponse>> getMaintenanceResponse() {
        return this.maintenanceResponse;
    }

    public static /* synthetic */ void getSurveyStatus$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getSurveyStatus(z);
    }

    public final void getSurveyStatus(boolean forceRefresh) {
        Object objFromJson;
        if (!forceRefresh && getPreference().is24HourCacheValid(CACHE_SURVEY_STATUS)) {
            SharedPrefManager preference = getPreference();
            String cache = preference.getCache(CACHE_SURVEY_STATUS);
            if (cache == null) {
                objFromJson = null;
            } else {
                try {
                    objFromJson = preference.getGson().fromJson(cache, (Class<Object>) PendingSurvey.class);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            PendingSurvey pendingSurvey = (PendingSurvey) objFromJson;
            if (pendingSurvey != null) {
                this.surveyResponse.postValue(Resource.INSTANCE.success(pendingSurvey));
                return;
            }
        }
        this.surveyResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<PendingSurvey> singleObserveOn = this.dashRepository.getPendingSurveyUrl().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<PendingSurvey, Unit> function1 = new Function1<PendingSurvey, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getSurveyStatus.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PendingSurvey pendingSurvey2) {
                invoke2(pendingSurvey2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PendingSurvey pendingSurvey2) {
                DashboardViewModel.this.getPreference().saveObjectCache(DashboardViewModel.CACHE_SURVEY_STATUS, pendingSurvey2);
                DashboardViewModel.this.surveyResponse.postValue(Resource.INSTANCE.success(pendingSurvey2));
            }
        };
        Consumer<? super PendingSurvey> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda12
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getSurveyStatus$lambda$17(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getSurveyStatus.2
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
                DashboardViewModel.this.surveyResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda13
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getSurveyStatus$lambda$18(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSurveyStatus$lambda$17(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSurveyStatus$lambda$18(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<PendingSurvey>> getSurveyStatusResponse() {
        return this.surveyResponse;
    }

    public static /* synthetic */ void getPendingSurveyStatus$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getPendingSurveyStatus(z);
    }

    public final void getPendingSurveyStatus(boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        SharedPrefManager preference = getPreference();
        final String str2 = CACHE_PENDING_SURVEY_STATUS;
        String eTag = preference.getETag(CACHE_PENDING_SURVEY_STATUS);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_PENDING_SURVEY_STATUS);
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) SurveyPending.class);
            } catch (Exception unused) {
            }
        }
        final SurveyPending surveyPending = (SurveyPending) objFromJson;
        this.surveyPendingResponse.postValue(Resource.INSTANCE.loading(surveyPending));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<SurveyPending>> singleObserveOn = this.dashRepository.getSurveyPendingStatusUrlApiCall(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<SurveyPending>, Unit> function1 = new Function1<Response<SurveyPending>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getPendingSurveyStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<SurveyPending> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<SurveyPending> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    SurveyPending surveyPendingBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? surveyPendingBody != null ? surveyPendingBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (surveyPendingBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, surveyPendingBody);
                        DashboardViewModel.this.surveyPendingResponse.postValue(Resource.INSTANCE.success(surveyPendingBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.surveyPendingResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (surveyPending != null) {
                    DashboardViewModel.this.surveyPendingResponse.postValue(Resource.INSTANCE.success(surveyPending));
                } else {
                    DashboardViewModel.this.surveyPendingResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<SurveyPending>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda16
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getPendingSurveyStatus$lambda$20(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getPendingSurveyStatus.2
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
                if (surveyPending != null) {
                    this.surveyPendingResponse.postValue(Resource.INSTANCE.success(surveyPending));
                } else {
                    this.surveyPendingResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda17
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getPendingSurveyStatus$lambda$21(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPendingSurveyStatus$lambda$20(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPendingSurveyStatus$lambda$21(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<SurveyPending>> getPendingSurveyStatusResponse() {
        return this.surveyPendingResponse;
    }

    public static /* synthetic */ void getPoSurveyStatus$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getPoSurveyStatus(z);
    }

    public final void getPoSurveyStatus(boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        SharedPrefManager preference = getPreference();
        final String str2 = CACHE_PO_SURVEY_STATUS;
        String eTag = preference.getETag(CACHE_PO_SURVEY_STATUS);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_PO_SURVEY_STATUS);
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) POSurveyPending.class);
            } catch (Exception unused) {
            }
        }
        final POSurveyPending pOSurveyPending = (POSurveyPending) objFromJson;
        this.poSurveyPendingResponse.postValue(Resource.INSTANCE.loading(pOSurveyPending));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<POSurveyPending>> singleObserveOn = this.dashRepository.getPoSurveyPendingStatusUrlApiCall(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<POSurveyPending>, Unit> function1 = new Function1<Response<POSurveyPending>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getPoSurveyStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<POSurveyPending> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<POSurveyPending> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    POSurveyPending pOSurveyPendingBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? pOSurveyPendingBody != null ? pOSurveyPendingBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (pOSurveyPendingBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, pOSurveyPendingBody);
                        DashboardViewModel.this.poSurveyPendingResponse.postValue(Resource.INSTANCE.success(pOSurveyPendingBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.poSurveyPendingResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (pOSurveyPending != null) {
                    DashboardViewModel.this.poSurveyPendingResponse.postValue(Resource.INSTANCE.success(pOSurveyPending));
                } else {
                    DashboardViewModel.this.poSurveyPendingResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<POSurveyPending>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda9
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getPoSurveyStatus$lambda$23(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getPoSurveyStatus.2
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
                if (pOSurveyPending != null) {
                    this.poSurveyPendingResponse.postValue(Resource.INSTANCE.success(pOSurveyPending));
                } else {
                    this.poSurveyPendingResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda10
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getPoSurveyStatus$lambda$24(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPoSurveyStatus$lambda$23(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPoSurveyStatus$lambda$24(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<POSurveyPending>> getPoSurveyStatusResponse() {
        return this.poSurveyPendingResponse;
    }

    public static /* synthetic */ void getCourseSurveyStatus$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getCourseSurveyStatus(z);
    }

    public final void getCourseSurveyStatus(boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        SharedPrefManager preference = getPreference();
        final String str2 = CACHE_COURSE_SURVEY_STATUS;
        String eTag = preference.getETag(CACHE_COURSE_SURVEY_STATUS);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_COURSE_SURVEY_STATUS);
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) CourseSurveyPending.class);
            } catch (Exception unused) {
            }
        }
        final CourseSurveyPending courseSurveyPending = (CourseSurveyPending) objFromJson;
        this.courseSurveyPendingResponse.postValue(Resource.INSTANCE.loading(courseSurveyPending));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<CourseSurveyPending>> singleObserveOn = this.dashRepository.getCourseSurveyPendingStatusUrlApiCall(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<CourseSurveyPending>, Unit> function1 = new Function1<Response<CourseSurveyPending>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getCourseSurveyStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<CourseSurveyPending> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<CourseSurveyPending> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    CourseSurveyPending courseSurveyPendingBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? courseSurveyPendingBody != null ? courseSurveyPendingBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (courseSurveyPendingBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, courseSurveyPendingBody);
                        DashboardViewModel.this.courseSurveyPendingResponse.postValue(Resource.INSTANCE.success(courseSurveyPendingBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.courseSurveyPendingResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (courseSurveyPending != null) {
                    DashboardViewModel.this.courseSurveyPendingResponse.postValue(Resource.INSTANCE.success(courseSurveyPending));
                } else {
                    DashboardViewModel.this.courseSurveyPendingResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<CourseSurveyPending>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda20
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getCourseSurveyStatus$lambda$26(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getCourseSurveyStatus.2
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
                if (courseSurveyPending != null) {
                    this.courseSurveyPendingResponse.postValue(Resource.INSTANCE.success(courseSurveyPending));
                } else {
                    this.courseSurveyPendingResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda21
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getCourseSurveyStatus$lambda$27(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCourseSurveyStatus$lambda$26(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCourseSurveyStatus$lambda$27(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<CourseSurveyPending>> getCourseSurveyStatusResponse() {
        return this.courseSurveyPendingResponse;
    }

    public static /* synthetic */ void getSurveyMandatoryStatus$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getSurveyMandatoryStatus(z);
    }

    public final void getSurveyMandatoryStatus(boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        SharedPrefManager preference = getPreference();
        final String str2 = CACHE_SURVEY_MANDATORY_STATUS;
        String eTag = preference.getETag(CACHE_SURVEY_MANDATORY_STATUS);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_SURVEY_MANDATORY_STATUS);
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) SurveyMandatory.class);
            } catch (Exception unused) {
            }
        }
        final SurveyMandatory surveyMandatory = (SurveyMandatory) objFromJson;
        this.surveyMandatoryResponse.postValue(Resource.INSTANCE.loading(surveyMandatory));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<SurveyMandatory>> singleObserveOn = this.dashRepository.getSurveyMandatoryStatusUrlApiCall(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<SurveyMandatory>, Unit> function1 = new Function1<Response<SurveyMandatory>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getSurveyMandatoryStatus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<SurveyMandatory> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<SurveyMandatory> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    SurveyMandatory surveyMandatoryBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? surveyMandatoryBody != null ? surveyMandatoryBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (surveyMandatoryBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, surveyMandatoryBody);
                        DashboardViewModel.this.surveyMandatoryResponse.postValue(Resource.INSTANCE.success(surveyMandatoryBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.surveyMandatoryResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (surveyMandatory != null) {
                    DashboardViewModel.this.surveyMandatoryResponse.postValue(Resource.INSTANCE.success(surveyMandatory));
                } else {
                    DashboardViewModel.this.surveyMandatoryResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<SurveyMandatory>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda24
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getSurveyMandatoryStatus$lambda$29(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getSurveyMandatoryStatus.2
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
                if (surveyMandatory != null) {
                    this.surveyMandatoryResponse.postValue(Resource.INSTANCE.success(surveyMandatory));
                } else {
                    this.surveyMandatoryResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda25
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getSurveyMandatoryStatus$lambda$30(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSurveyMandatoryStatus$lambda$29(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSurveyMandatoryStatus$lambda$30(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<SurveyMandatory>> getSurveyMandatoryStatusResponse() {
        return this.surveyMandatoryResponse;
    }

    public static /* synthetic */ void getResult$default(DashboardViewModel dashboardViewModel, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        dashboardViewModel.getResult(str, z);
    }

    public final void getResult(String id, boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        Object objFromJson;
        Intrinsics.checkNotNullParameter(id, "id");
        final String str2 = CACHE_RESULT_PREFIX + id;
        Object objFromJson2 = null;
        if (!forceRefresh && getPreference().isCacheValidForTodayIST(str2)) {
            SharedPrefManager preference = getPreference();
            String cache = preference.getCache(str2);
            if (cache == null) {
                objFromJson = null;
            } else {
                try {
                    objFromJson = preference.getGson().fromJson(cache, (Class<Object>) UnivTotalResponse.class);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            UnivTotalResponse univTotalResponse = (UnivTotalResponse) objFromJson;
            if (univTotalResponse != null) {
                this.resultResponse.postValue(Resource.INSTANCE.success(univTotalResponse));
                return;
            }
        }
        String eTag = getPreference().getETag(str2);
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache2 = preference2.getCache(str2);
        if (cache2 != null) {
            try {
                objFromJson2 = preference2.getGson().fromJson(cache2, (Class<Object>) UnivTotalResponse.class);
            } catch (Exception unused2) {
            }
        }
        final UnivTotalResponse univTotalResponse2 = (UnivTotalResponse) objFromJson2;
        this.resultResponse.postValue(Resource.INSTANCE.loading(univTotalResponse2));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<UnivTotalResponse>> singleObserveOn = this.dashRepository.getResultUnivApiCall(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<UnivTotalResponse>, Unit> function1 = new Function1<Response<UnivTotalResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getResult.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<UnivTotalResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<UnivTotalResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    UnivTotalResponse univTotalResponseBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? univTotalResponseBody != null ? univTotalResponseBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (univTotalResponseBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, univTotalResponseBody);
                        DashboardViewModel.this.resultResponse.postValue(Resource.INSTANCE.success(univTotalResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.resultResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (univTotalResponse2 != null) {
                    DashboardViewModel.this.getPreference().saveObjectCache(str2, univTotalResponse2);
                    DashboardViewModel.this.resultResponse.postValue(Resource.INSTANCE.success(univTotalResponse2));
                } else {
                    DashboardViewModel.this.resultResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<UnivTotalResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda22
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getResult$lambda$32(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getResult.2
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
                if (univTotalResponse2 != null) {
                    this.resultResponse.postValue(Resource.INSTANCE.success(univTotalResponse2));
                } else {
                    this.resultResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda23
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getResult$lambda$33(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getResult$lambda$32(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getResult$lambda$33(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<UnivTotalResponse>> getResultResponse() {
        return this.resultResponse;
    }

    public static /* synthetic */ void getCalendarEventts$default(DashboardViewModel dashboardViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dashboardViewModel.getCalendarEventts(z);
    }

    public final void getCalendarEventts(boolean forceRefresh) {
        String str;
        String strReplace$default;
        String strReplace$default2;
        SharedPrefManager preference = getPreference();
        final String str2 = CACHE_CALENDAR_EVENTS;
        String eTag = preference.getETag(CACHE_CALENDAR_EVENTS);
        Object objFromJson = null;
        if (eTag == null || (strReplace$default = StringsKt.replace$default(eTag, "W/", "", false, 4, (Object) null)) == null || (strReplace$default2 = StringsKt.replace$default(strReplace$default, "\"", "", false, 4, (Object) null)) == null) {
            str = null;
        } else {
            str = "\"" + strReplace$default2 + "\"";
        }
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_CALENDAR_EVENTS);
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) CalendarResponse.class);
            } catch (Exception unused) {
            }
        }
        final CalendarResponse calendarResponse = (CalendarResponse) objFromJson;
        this.calEventsResponse.postValue(Resource.INSTANCE.loading(calendarResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<CalendarResponse>> singleObserveOn = this.dashRepository.getCalendarEventApiCall(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<CalendarResponse>, Unit> function1 = new Function1<Response<CalendarResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getCalendarEventts.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Response<CalendarResponse> response) {
                invoke2(response);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Response<CalendarResponse> response) {
                int iCode = response.code();
                if (iCode == 200) {
                    CalendarResponse calendarResponseBody = response.body();
                    String str3 = response.headers().get("ETag");
                    String str4 = str3 == null ? calendarResponseBody != null ? calendarResponseBody.get_etag() : null : str3;
                    String strReplace$default3 = str4 != null ? StringsKt.replace$default(str4, "\"", "", false, 4, (Object) null) : null;
                    if (strReplace$default3 != null) {
                        DashboardViewModel.this.getPreference().saveETag(str2, strReplace$default3);
                    }
                    if (calendarResponseBody != null) {
                        DashboardViewModel.this.getPreference().saveObjectCache(str2, calendarResponseBody);
                        DashboardViewModel.this.calEventsResponse.postValue(Resource.INSTANCE.success(calendarResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    DashboardViewModel.this.calEventsResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (calendarResponse != null) {
                    DashboardViewModel.this.calEventsResponse.postValue(Resource.INSTANCE.success(calendarResponse));
                } else {
                    DashboardViewModel.this.calEventsResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<CalendarResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda26
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getCalendarEventts$lambda$35(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getCalendarEventts.2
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
                if (calendarResponse != null) {
                    this.calEventsResponse.postValue(Resource.INSTANCE.success(calendarResponse));
                } else {
                    this.calEventsResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda27
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getCalendarEventts$lambda$36(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCalendarEventts$lambda$35(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getCalendarEventts$lambda$36(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<CalendarResponse>> getEventsResponse() {
        return this.calEventsResponse;
    }

    public final void getSemesterData() {
        this.semResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ArrayList<Semester>> singleObserveOn = this.dashRepository.getSemestersApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ArrayList<Semester>, Unit> function1 = new Function1<ArrayList<Semester>, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getSemesterData.1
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
                DashboardViewModel.this.semResponse.postValue(Resource.INSTANCE.success(arrayList));
            }
        };
        Consumer<? super ArrayList<Semester>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getSemesterData$lambda$37(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel.getSemesterData.2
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
                DashboardViewModel.this.semResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.DashboardViewModel$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DashboardViewModel.getSemesterData$lambda$38(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSemesterData$lambda$37(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getSemesterData$lambda$38(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ArrayList<Semester>>> getSemesterResponse() {
        return this.semResponse;
    }

    private final boolean isSameDay(long timestamp) {
        if (timestamp == 0) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        Calendar calendar2 = Calendar.getInstance();
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public final Pair<String, String> getWeekRange(String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        Calendar calendar = Calendar.getInstance();
        Date date = simpleDateFormat.parse(dateStr);
        Intrinsics.checkNotNull(date);
        calendar.setTime(date);
        calendar.set(7, 2);
        String str = simpleDateFormat.format(calendar.getTime());
        calendar.add(5, 6);
        return new Pair<>(str, simpleDateFormat.format(calendar.getTime()));
    }

    public static /* synthetic */ void loadDashboardSequentially$default(DashboardViewModel dashboardViewModel, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        dashboardViewModel.loadDashboardSequentially(str, str2, z);
    }

    public final void loadDashboardSequentially(String date, String hostel, boolean forceRefresh) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (this.isLoadingDashboard) {
            return;
        }
        this.isLoadingDashboard = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C02491(hostel, date, forceRefresh, null), 3, null);
    }

    /* JADX INFO: renamed from: in.etuwa.app.ui.dashboard.DashboardViewModel$loadDashboardSequentially$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DashboardViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "in.etuwa.app.ui.dashboard.DashboardViewModel$loadDashboardSequentially$1", f = "DashboardViewModel.kt", i = {}, l = {PointerIconCompat.TYPE_VERTICAL_TEXT, PointerIconCompat.TYPE_ALL_SCROLL, PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW, PointerIconCompat.TYPE_GRABBING, InputDeviceCompat.SOURCE_GAMEPAD}, m = "invokeSuspend", n = {}, s = {})
    static final class C02491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $date;
        final /* synthetic */ boolean $forceRefresh;
        final /* synthetic */ String $hostel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02491(String str, String str2, boolean z, Continuation<? super C02491> continuation) {
            super(2, continuation);
            this.$hostel = str;
            this.$date = str2;
            this.$forceRefresh = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DashboardViewModel.this.new C02491(this.$hostel, this.$date, this.$forceRefresh, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C02491) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00ac A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:32:0x00cb A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x00ea A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DashboardViewModel.getDashData$default(DashboardViewModel.this, this.$hostel, false, 2, null);
                    this.label = 1;
                    if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        DashboardViewModel dashboardViewModel = DashboardViewModel.this;
                        dashboardViewModel.getResult(dashboardViewModel.getPreference().getUserSemId(), this.$forceRefresh);
                        this.label = 3;
                        if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        DashboardViewModel.getMaintenance$default(DashboardViewModel.this, false, 1, null);
                        this.label = 4;
                        if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        DashboardViewModel.getNotice$default(DashboardViewModel.this, false, 1, null);
                        this.label = 5;
                        if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 3) {
                        ResultKt.throwOnFailure(obj);
                        DashboardViewModel.getMaintenance$default(DashboardViewModel.this, false, 1, null);
                        this.label = 4;
                        if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        DashboardViewModel.getNotice$default(DashboardViewModel.this, false, 1, null);
                        this.label = 5;
                        if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i == 4) {
                        ResultKt.throwOnFailure(obj);
                        DashboardViewModel.getNotice$default(DashboardViewModel.this, false, 1, null);
                        this.label = 5;
                        if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    DashboardViewModel.getCalendarEventts$default(DashboardViewModel.this, false, 1, null);
                    DashboardViewModel.this.isLoadingDashboard = false;
                    return Unit.INSTANCE;
                }
                DashboardViewModel.getTimeTableData$default(DashboardViewModel.this, this.$date, false, 2, null);
                this.label = 2;
                if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                DashboardViewModel dashboardViewModel2 = DashboardViewModel.this;
                dashboardViewModel2.getResult(dashboardViewModel2.getPreference().getUserSemId(), this.$forceRefresh);
                this.label = 3;
                if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                DashboardViewModel.getMaintenance$default(DashboardViewModel.this, false, 1, null);
                this.label = 4;
                if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                DashboardViewModel.getNotice$default(DashboardViewModel.this, false, 1, null);
                this.label = 5;
                if (DelayKt.delay(RangesKt.random(new IntRange(300, FontWeights.EXTRA_BOLD), Random.INSTANCE), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                DashboardViewModel.getCalendarEventts$default(DashboardViewModel.this, false, 1, null);
                DashboardViewModel.this.isLoadingDashboard = false;
                return Unit.INSTANCE;
            } catch (Throwable th) {
                DashboardViewModel.this.isLoadingDashboard = false;
                throw th;
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}