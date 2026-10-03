package in.etuwa.app.ui.dashboard.changepic;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.SuccessResponse;
import in.etuwa.app.data.model.dash.DashResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.DashRepository;
import in.etuwa.app.helper.ProgressRequestBody;
import in.etuwa.app.utils.Resource;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.net.SocketTimeoutException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.MultipartBody;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
import retrofit2.Response;

/* JADX INFO: compiled from: ChangeProPicDialogViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class ChangeProPicDialogViewModel extends ViewModel implements KoinComponent {
    private final CompositeDisposable compositeDisposable;
    private final DashRepository dashRepository;
    private final MutableLiveData<Resource<DashResponse>> dashResponse;
    private boolean isDataLoaded;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private MutableLiveData<Resource<Float>> progressResponse;
    private MutableLiveData<Resource<SuccessResponse>> uploadResponse;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public ChangeProPicDialogViewModel(DashRepository dashRepository) {
        Intrinsics.checkNotNullParameter(dashRepository, "dashRepository");
        this.dashRepository = dashRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.uploadResponse = new MutableLiveData<>();
        this.progressResponse = new MutableLiveData<>();
        this.dashResponse = new MutableLiveData<>();
        final ChangeProPicDialogViewModel changeProPicDialogViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = changeProPicDialogViewModel;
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

    public final MutableLiveData<Resource<SuccessResponse>> getUploadResponse() {
        return this.uploadResponse;
    }

    public final void setUploadResponse(MutableLiveData<Resource<SuccessResponse>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.uploadResponse = mutableLiveData;
    }

    public final MutableLiveData<Resource<Float>> getProgressResponse() {
        return this.progressResponse;
    }

    public final void setProgressResponse(MutableLiveData<Resource<Float>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.progressResponse = mutableLiveData;
    }

    public final MutableLiveData<Resource<DashResponse>> getDashResponse() {
        return this.dashResponse;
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
        if (Intrinsics.areEqual(getPreference().getBaseUrl(), "https://nssce.etlab.in/androidapp/mobile/")) {
            getDashData("99");
        } else {
            getDashData(null);
        }
    }

    public final void getDashData(String hostel) {
        final String str = "cache_dash";
        String eTag = getPreference().getETag("cache_dash");
        final DashResponse dashCache = getPreference().getDashCache();
        this.dashResponse.postValue(Resource.INSTANCE.loading(dashCache));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<DashResponse>> singleObserveOn = this.dashRepository.getDashApiCall(eTag).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<DashResponse>, Unit> function1 = new Function1<Response<DashResponse>, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.getDashData.1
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
                    String str2 = response.headers().get("ETag");
                    if (str2 != null) {
                        ChangeProPicDialogViewModel.this.getPreference().saveETag(str, str2);
                    }
                    if (dashResponseBody != null) {
                        ChangeProPicDialogViewModel.this.getPreference().setDashCache(dashResponseBody);
                        ChangeProPicDialogViewModel.this.getDashResponse().postValue(Resource.INSTANCE.success(dashResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode == 304) {
                    if (dashCache != null) {
                        ChangeProPicDialogViewModel.this.getDashResponse().postValue(Resource.INSTANCE.success(dashCache));
                        return;
                    } else {
                        ChangeProPicDialogViewModel.this.getDashResponse().postValue(Resource.INSTANCE.exception("No cache"));
                        return;
                    }
                }
                ChangeProPicDialogViewModel.this.getDashResponse().postValue(Resource.INSTANCE.exception("Error " + response.code()));
            }
        };
        Consumer<? super Response<DashResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ChangeProPicDialogViewModel.getDashData$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.getDashData.2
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
                    this.getDashResponse().postValue(Resource.INSTANCE.success(dashCache));
                } else {
                    this.getDashResponse().postValue(Resource.INSTANCE.exception(th.getMessage()));
                }
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ChangeProPicDialogViewModel.getDashData$lambda$1(function2, obj);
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

    public final MutableLiveData<Resource<DashResponse>> getResponse() {
        return this.dashResponse;
    }

    public final void uploadProPic(File filePath) {
        try {
            Intrinsics.checkNotNull(filePath);
            ProgressRequestBody progressRequestBody = new ProgressRequestBody(filePath, FilesKt.getExtension(filePath), 1);
            MultipartBody.Part partCreateFormData = MultipartBody.Part.INSTANCE.createFormData("uploadedFile", filePath.getName(), progressRequestBody);
            Observable<Float> observableSubscribeOn = progressRequestBody.getProgressSubject().subscribeOn(Schedulers.io());
            final Function1<Float, Unit> function1 = new Function1<Float, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.uploadProPic.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    invoke2(f);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Float f) {
                    ChangeProPicDialogViewModel.this.getProgressResponse().postValue(Resource.INSTANCE.success(f));
                }
            };
            observableSubscribeOn.subscribe(new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda2
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ChangeProPicDialogViewModel.uploadProPic$lambda$2(function1, obj);
                }
            });
            CompositeDisposable compositeDisposable = this.compositeDisposable;
            Observable<SuccessResponse> observableObserveOn = this.dashRepository.updateProPicApiCall(partCreateFormData, null).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final Function1<SuccessResponse, Unit> function2 = new Function1<SuccessResponse, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.uploadProPic.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SuccessResponse successResponse) {
                    invoke2(successResponse);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SuccessResponse successResponse) {
                    ChangeProPicDialogViewModel.this.getUploadResponse().postValue(Resource.INSTANCE.success(successResponse));
                }
            };
            Consumer<? super SuccessResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda3
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ChangeProPicDialogViewModel.uploadProPic$lambda$3(function2, obj);
                }
            };
            final Function1<Throwable, Unit> function3 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.uploadProPic.3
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
                    if (th instanceof SocketTimeoutException) {
                        ChangeProPicDialogViewModel.this.getUploadResponse().postValue(Resource.INSTANCE.exception("Time out. Please try again."));
                    } else {
                        ChangeProPicDialogViewModel.this.getUploadResponse().postValue(Resource.INSTANCE.exception(th.getMessage()));
                    }
                }
            };
            compositeDisposable.add(observableObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda4
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ChangeProPicDialogViewModel.uploadProPic$lambda$4(function3, obj);
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadProPic$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadProPic$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadProPic$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void uploadSignPic(File signPath) {
        try {
            Intrinsics.checkNotNull(signPath);
            ProgressRequestBody progressRequestBody = new ProgressRequestBody(signPath, FilesKt.getExtension(signPath), 1);
            MultipartBody.Part partCreateFormData = MultipartBody.Part.INSTANCE.createFormData("uploadedSign", signPath.getName(), progressRequestBody);
            Observable<Float> observableSubscribeOn = progressRequestBody.getProgressSubject().subscribeOn(Schedulers.io());
            final Function1<Float, Unit> function1 = new Function1<Float, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.uploadSignPic.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    invoke2(f);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Float f) {
                    ChangeProPicDialogViewModel.this.getProgressResponse().postValue(Resource.INSTANCE.success(f));
                }
            };
            observableSubscribeOn.subscribe(new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda5
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ChangeProPicDialogViewModel.uploadSignPic$lambda$5(function1, obj);
                }
            });
            CompositeDisposable compositeDisposable = this.compositeDisposable;
            Observable<SuccessResponse> observableObserveOn = this.dashRepository.updateProPicApiCall(null, partCreateFormData).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final Function1<SuccessResponse, Unit> function2 = new Function1<SuccessResponse, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.uploadSignPic.2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SuccessResponse successResponse) {
                    invoke2(successResponse);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SuccessResponse successResponse) {
                    ChangeProPicDialogViewModel.this.getUploadResponse().postValue(Resource.INSTANCE.success(successResponse));
                }
            };
            Consumer<? super SuccessResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda6
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ChangeProPicDialogViewModel.uploadSignPic$lambda$6(function2, obj);
                }
            };
            final Function1<Throwable, Unit> function3 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel.uploadSignPic.3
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
                    if (th instanceof SocketTimeoutException) {
                        ChangeProPicDialogViewModel.this.getUploadResponse().postValue(Resource.INSTANCE.exception("Time out. Please try again."));
                    } else {
                        ChangeProPicDialogViewModel.this.getUploadResponse().postValue(Resource.INSTANCE.exception(th.getMessage()));
                    }
                }
            };
            compositeDisposable.add(observableObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.dashboard.changepic.ChangeProPicDialogViewModel$$ExternalSyntheticLambda7
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    ChangeProPicDialogViewModel.uploadSignPic$lambda$7(function3, obj);
                }
            }));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadSignPic$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadSignPic$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadSignPic$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}