package in.etuwa.app.data.network;

import in.etuwa.app.data.preference.SharedPrefManager;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: ApiClient.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ApiClient implements KoinComponent {
    public static final ApiClient INSTANCE;
    private static final HttpLoggingInterceptor logger;
    private static final OkHttpClient okHttpClient;

    /* JADX INFO: renamed from: preferenceManager$delegate, reason: from kotlin metadata */
    private static final Lazy preferenceManager;

    private ApiClient() {
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    static {
        ApiClient apiClient = new ApiClient();
        INSTANCE = apiClient;
        final ApiClient apiClient2 = apiClient;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        preferenceManager = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.data.network.ApiClient$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = apiClient2;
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
        HttpLoggingInterceptor level = new HttpLoggingInterceptor(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0).setLevel(HttpLoggingInterceptor.Level.BODY);
        logger = level;
        okHttpClient = new OkHttpClient.Builder().connectTimeout(20L, TimeUnit.MINUTES).readTimeout(20L, TimeUnit.MINUTES).writeTimeout(20L, TimeUnit.MINUTES).addInterceptor(level).addInterceptor(new Interceptor() { // from class: in.etuwa.app.data.network.ApiClient$special$$inlined$-addInterceptor$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                Request.Builder builderUrl;
                Intrinsics.checkNotNullParameter(chain, "chain");
                Request request = chain.request();
                HttpUrl httpUrlBuild = request.url().newBuilder().build();
                if (request.header("No-Authentication") == null) {
                    builderUrl = request.newBuilder().method(request.method(), request.body()).addHeader("Authorization", "Bearer " + ApiClient.INSTANCE.getPreferenceManager().getToken()).url(httpUrlBuild);
                } else {
                    builderUrl = request.newBuilder().method(request.method(), request.body()).url(httpUrlBuild);
                }
                return chain.proceed(builderUrl.build());
            }
        }).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreferenceManager() {
        return (SharedPrefManager) preferenceManager.getValue();
    }

    public final ApiService getInstance() {
        Object objCreate = new Retrofit.Builder().baseUrl(getPreferenceManager().getBaseUrl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(okHttpClient).build().create(ApiService.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "retrofit.create(ApiService::class.java)");
        return (ApiService) objCreate;
    }
}