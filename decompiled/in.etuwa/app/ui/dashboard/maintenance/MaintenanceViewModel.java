package in.etuwa.app.ui.dashboard.maintenance;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.dash.MaintenanceResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.DashRepository;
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

/* JADX INFO: compiled from: MaintenanceViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class MaintenanceViewModel extends ViewModel implements KoinComponent {
    private final CompositeDisposable compositeDisposable;
    private final DashRepository dashRepository;
    private final MutableLiveData<Resource<MaintenanceResponse>> maintenanceResponse;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    public MaintenanceViewModel(DashRepository dashRepository) {
        Intrinsics.checkNotNullParameter(dashRepository, "dashRepository");
        this.dashRepository = dashRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.maintenanceResponse = new MutableLiveData<>();
        final MaintenanceViewModel maintenanceViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.dashboard.maintenance.MaintenanceViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = maintenanceViewModel;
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

    public final MutableLiveData<Resource<MaintenanceResponse>> getMaintenanceResponse() {
        return this.maintenanceResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final void getDashData() {
        final String str = "cache_maintenance";
        String eTag = getPreference().getETag("cache_maintenance");
        SharedPrefManager preference = getPreference();
        String cache = preference.getCache("cache_maintenance");
        Object objFromJson = null;
        if (cache != null) {
            try {
                objFromJson = preference.getGson().fromJson(cache, (Class<Object>) MaintenanceResponse.class);
            } catch (Exception unused) {
            }
        }
        final MaintenanceResponse maintenanceResponse = (MaintenanceResponse) objFromJson;
        this.maintenanceResponse.postValue(Resource.INSTANCE.loading(maintenanceResponse));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<MaintenanceResponse>> singleObserveOn = this.dashRepository.getMaintenanceUrl(eTag).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<MaintenanceResponse>, Unit> function1 = new Function1<Response<MaintenanceResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.maintenance.MaintenanceViewModel.getDashData.1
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
                    String str2 = response.headers().get("ETag");
                    if (str2 != null) {
                        MaintenanceViewModel.this.getPreference().saveETag(str, str2);
                    }
                    if (maintenanceResponseBody != null) {
                        MaintenanceViewModel.this.getPreference().saveObjectCache(str, maintenanceResponseBody);
                        MaintenanceViewModel.this.getMaintenanceResponse().postValue(Resource.INSTANCE.success(maintenanceResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode == 304) {
                    if (maintenanceResponse != null) {
                        MaintenanceViewModel.this.getMaintenanceResponse().postValue(Resource.INSTANCE.success(maintenanceResponse));
                        return;
                    } else {
                        MaintenanceViewModel.this.getMaintenanceResponse().postValue(Resource.INSTANCE.exception("No cache"));
                        return;
                    }
                }
                MaintenanceViewModel.this.getMaintenanceResponse().postValue(Resource.INSTANCE.exception("Error " + response.code()));
            }
        };
        Consumer<? super Response<MaintenanceResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.maintenance.MaintenanceViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                MaintenanceViewModel.getDashData$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.maintenance.MaintenanceViewModel.getDashData.2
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
                    this.getMaintenanceResponse().postValue(Resource.INSTANCE.success(maintenanceResponse));
                } else {
                    this.getMaintenanceResponse().postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.maintenance.MaintenanceViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                MaintenanceViewModel.getDashData$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDashData$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDashData$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<MaintenanceResponse>> getResponse() {
        return this.maintenanceResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}