package in.etuwa.app.ui.notice;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.noticeboard.NoticeJeccResponse;
import in.etuwa.app.data.model.noticeboard.NoticeResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.CommonRepository;
import in.etuwa.app.utils.AppConstant;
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

/* JADX INFO: compiled from: NoticeViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NoticeViewModel extends ViewModel implements KoinComponent {
    private static final String CACHE_NOTICE = "cache_notice";
    private final CommonRepository commonRepository;
    private final CompositeDisposable compositeDisposable;
    private MutableLiveData<Resource<NoticeResponse>> noticeMainResponse;
    private MutableLiveData<Resource<NoticeResponse>> noticeResponse;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;

    public NoticeViewModel(CommonRepository commonRepository) {
        Intrinsics.checkNotNullParameter(commonRepository, "commonRepository");
        this.commonRepository = commonRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.noticeResponse = new MutableLiveData<>();
        this.noticeMainResponse = new MutableLiveData<>();
        final NoticeViewModel noticeViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.notice.NoticeViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = noticeViewModel;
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

    public final void getNotice() {
        this.noticeResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<NoticeJeccResponse> singleObserveOn = this.commonRepository.getNoticeClassJeccApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final AnonymousClass1 anonymousClass1 = new Function1<NoticeJeccResponse, Unit>() { // from class: in.etuwa.app.ui.notice.NoticeViewModel.getNotice.1
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NoticeJeccResponse noticeJeccResponse) {
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NoticeJeccResponse noticeJeccResponse) {
                invoke2(noticeJeccResponse);
                return Unit.INSTANCE;
            }
        };
        Consumer<? super NoticeJeccResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.notice.NoticeViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                NoticeViewModel.getNotice$lambda$0(anonymousClass1, obj);
            }
        };
        final Function1<Throwable, Unit> function1 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.notice.NoticeViewModel.getNotice.2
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
                NoticeViewModel.this.noticeResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.notice.NoticeViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                NoticeViewModel.getNotice$lambda$1(function1, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNotice$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNotice$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<NoticeResponse>> getResponse() {
        return this.noticeResponse;
    }

    public final void getNoticeMain() {
        Object objFromJson;
        String eTag = getPreference().getETag(CACHE_NOTICE);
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
        Single<Response<NoticeResponse>> singleObserveOn = this.commonRepository.getNoticeWithETag(eTag).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<NoticeResponse>, Unit> function1 = new Function1<Response<NoticeResponse>, Unit>() { // from class: in.etuwa.app.ui.notice.NoticeViewModel.getNoticeMain.1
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
                    String str = response.headers().get("ETag");
                    if (str != null) {
                        NoticeViewModel.this.getPreference().saveETag(NoticeViewModel.CACHE_NOTICE, str);
                    }
                    if (noticeResponseBody != null) {
                        NoticeViewModel.this.getPreference().saveObjectCache(NoticeViewModel.CACHE_NOTICE, noticeResponseBody);
                        NoticeViewModel.this.noticeResponse.postValue(Resource.INSTANCE.success(noticeResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode != 304) {
                    NoticeViewModel.this.noticeResponse.postValue(Resource.INSTANCE.exception("Error " + response.code()));
                    return;
                }
                if (noticeResponse != null) {
                    NoticeViewModel.this.noticeResponse.postValue(Resource.INSTANCE.success(noticeResponse));
                } else {
                    NoticeViewModel.this.noticeResponse.postValue(Resource.INSTANCE.exception("No cache available"));
                }
            }
        };
        Consumer<? super Response<NoticeResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.notice.NoticeViewModel$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                NoticeViewModel.getNoticeMain$lambda$2(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.notice.NoticeViewModel.getNoticeMain.2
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
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.notice.NoticeViewModel$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                NoticeViewModel.getNoticeMain$lambda$3(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNoticeMain$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getNoticeMain$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<NoticeResponse>> getResponseMain() {
        return this.noticeMainResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}