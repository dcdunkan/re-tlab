package in.etuwa.app.ui.calendar;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.calendar.CalendarResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.MainRepository;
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

/* JADX INFO: compiled from: CalendarViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class CalendarViewModel extends ViewModel implements KoinComponent {
    private static final String CACHE_CALENDAR_EVENTS = "cache_calendar_events";
    private final CompositeDisposable compositeDisposable;
    private MutableLiveData<Resource<CalendarResponse>> eventResponse;
    private boolean isDataLoaded;
    private final MainRepository mainRepository;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    public CalendarViewModel(MainRepository mainRepository) {
        Intrinsics.checkNotNullParameter(mainRepository, "mainRepository");
        this.mainRepository = mainRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.eventResponse = new MutableLiveData<>();
        final CalendarViewModel calendarViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.calendar.CalendarViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = calendarViewModel;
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
        loadDataIfNeeded();
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final void loadDataIfNeeded() {
        if (this.isDataLoaded) {
            return;
        }
        this.isDataLoaded = true;
        getEvents();
    }

    private final void getEvents() {
        SharedPrefManager preference = getPreference();
        final String str = CACHE_CALENDAR_EVENTS;
        String eTag = preference.getETag(CACHE_CALENDAR_EVENTS);
        SharedPrefManager preference2 = getPreference();
        String cache = preference2.getCache(CACHE_CALENDAR_EVENTS);
        Object objFromJson = null;
        if (cache != null) {
            try {
                objFromJson = preference2.getGson().fromJson(cache, (Class<Object>) CalendarResponse.class);
            } catch (Exception unused) {
            }
        }
        final CalendarResponse calendarResponse = (CalendarResponse) objFromJson;
        this.eventResponse.postValue(Resource.INSTANCE.loading(calendarResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<CalendarResponse>> singleObserveOn = this.mainRepository.getCalendarEvents(eTag).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<CalendarResponse>, Unit> function1 = new Function1<Response<CalendarResponse>, Unit>() { // from class: in.etuwa.app.ui.calendar.CalendarViewModel.getEvents.1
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
                    String str2 = response.headers().get("ETag");
                    if (str2 != null) {
                        CalendarViewModel.this.getPreference().saveETag(str, str2);
                    }
                    if (calendarResponseBody != null) {
                        CalendarViewModel.this.getPreference().saveObjectCache(str, calendarResponseBody);
                        CalendarViewModel.this.eventResponse.postValue(Resource.INSTANCE.success(calendarResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    CalendarViewModel.this.eventResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (calendarResponse != null) {
                    CalendarViewModel.this.eventResponse.postValue(Resource.INSTANCE.success(calendarResponse));
                } else {
                    CalendarViewModel.this.eventResponse.postValue(Resource.INSTANCE.exception("No cache"));
                }
            }
        };
        Consumer<? super Response<CalendarResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.calendar.CalendarViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                CalendarViewModel.getEvents$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.calendar.CalendarViewModel.getEvents.2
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
                    this.eventResponse.postValue(Resource.INSTANCE.success(calendarResponse));
                } else {
                    this.eventResponse.postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.calendar.CalendarViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                CalendarViewModel.getEvents$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEvents$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getEvents$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<CalendarResponse>> getResponse() {
        return this.eventResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}