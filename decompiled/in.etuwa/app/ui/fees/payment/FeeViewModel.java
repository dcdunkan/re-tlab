package in.etuwa.app.ui.fees.payment;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.dash.DashResponse;
import in.etuwa.app.data.model.fee.FeeResponse;
import in.etuwa.app.data.model.fee.FeeSreeChitraUrl;
import in.etuwa.app.data.model.fee.FeeUrlResponse;
import in.etuwa.app.data.model.fee.feeheadgroups.FeeHeadGroupResponse;
import in.etuwa.app.data.model.fee.installment.InstallmentResponse;
import in.etuwa.app.data.preference.SharedPrefManager;
import in.etuwa.app.data.repository.FeeRepository;
import in.etuwa.app.utils.AppConstant;
import in.etuwa.app.utils.Resource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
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

/* JADX INFO: compiled from: FeeViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeeViewModel extends ViewModel implements KoinComponent {
    private final CompositeDisposable compositeDisposable;
    private final MutableLiveData<Resource<DashResponse>> dashResponse;
    private MutableLiveData<Resource<FeeHeadGroupResponse>> feeHeadResponse;
    private final FeeRepository feeRepository;
    private MutableLiveData<Resource<FeeResponse>> feeResponse;
    private MutableLiveData<Resource<InstallmentResponse>> instalmentResponse;
    private MutableLiveData<Resource<FeeSreeChitraUrl>> payFeeSreeChitraResponse;
    private MutableLiveData<Resource<FeeUrlResponse>> payResponse;

    /* JADX INFO: renamed from: preference$delegate, reason: from kotlin metadata */
    private final Lazy preference;
    private MutableLiveData<Resource<FeeUrlResponse>> submitResponse;

    public FeeViewModel(FeeRepository feeRepository) {
        Intrinsics.checkNotNullParameter(feeRepository, "feeRepository");
        this.feeRepository = feeRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.feeResponse = new MutableLiveData<>();
        this.feeHeadResponse = new MutableLiveData<>();
        this.submitResponse = new MutableLiveData<>();
        this.instalmentResponse = new MutableLiveData<>();
        this.payResponse = new MutableLiveData<>();
        this.payFeeSreeChitraResponse = new MutableLiveData<>();
        this.dashResponse = new MutableLiveData<>();
        final FeeViewModel feeViewModel = this;
        LazyThreadSafetyMode lazyThreadSafetyModeDefaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.preference = LazyKt.lazy(lazyThreadSafetyModeDefaultLazyMode, (Function0) new Function0<SharedPrefManager>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [in.etuwa.app.data.preference.SharedPrefManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPrefManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = feeViewModel;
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

    public final MutableLiveData<Resource<FeeHeadGroupResponse>> getFeeHeadResponse() {
        return this.feeHeadResponse;
    }

    public final void setFeeHeadResponse(MutableLiveData<Resource<FeeHeadGroupResponse>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.feeHeadResponse = mutableLiveData;
    }

    public final MutableLiveData<Resource<FeeUrlResponse>> getSubmitResponse() {
        return this.submitResponse;
    }

    public final void setSubmitResponse(MutableLiveData<Resource<FeeUrlResponse>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.submitResponse = mutableLiveData;
    }

    public final MutableLiveData<Resource<InstallmentResponse>> getInstalmentResponse() {
        return this.instalmentResponse;
    }

    public final void setInstalmentResponse(MutableLiveData<Resource<InstallmentResponse>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.instalmentResponse = mutableLiveData;
    }

    public final MutableLiveData<Resource<FeeUrlResponse>> getPayResponse() {
        return this.payResponse;
    }

    public final void setPayResponse(MutableLiveData<Resource<FeeUrlResponse>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.payResponse = mutableLiveData;
    }

    public final MutableLiveData<Resource<FeeSreeChitraUrl>> getPayFeeSreeChitraResponse() {
        return this.payFeeSreeChitraResponse;
    }

    public final void setPayFeeSreeChitraResponse(MutableLiveData<Resource<FeeSreeChitraUrl>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.payFeeSreeChitraResponse = mutableLiveData;
    }

    public final MutableLiveData<Resource<DashResponse>> getDashResponse() {
        return this.dashResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPrefManager getPreference() {
        return (SharedPrefManager) this.preference.getValue();
    }

    public final void getInstallments() {
        this.instalmentResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<InstallmentResponse> singleObserveOn = this.feeRepository.getFeeInstallmentsApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<InstallmentResponse, Unit> function1 = new Function1<InstallmentResponse, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getInstallments.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InstallmentResponse installmentResponse) {
                invoke2(installmentResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InstallmentResponse installmentResponse) {
                FeeViewModel.this.getInstalmentResponse().postValue(Resource.INSTANCE.success(installmentResponse));
            }
        };
        Consumer<? super InstallmentResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getInstallments$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getInstallments.2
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
                FeeViewModel.this.getInstalmentResponse().postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getInstallments$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getInstallments$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getInstallments$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void getFees(String installment) {
        this.feeResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<FeeResponse> singleObserveOn = this.feeRepository.getFeesApiCall(installment).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<FeeResponse, Unit> function1 = new Function1<FeeResponse, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getFees.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeeResponse feeResponse) {
                invoke2(feeResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FeeResponse feeResponse) {
                FeeViewModel.this.feeResponse.postValue(Resource.INSTANCE.success(feeResponse));
            }
        };
        Consumer<? super FeeResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda12
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getFees$lambda$2(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getFees.2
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
                FeeViewModel.this.feeResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda13
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getFees$lambda$3(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFees$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFees$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void getFeesHead() {
        this.feeHeadResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<FeeHeadGroupResponse> singleObserveOn = this.feeRepository.getFeeHeadApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<FeeHeadGroupResponse, Unit> function1 = new Function1<FeeHeadGroupResponse, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getFeesHead.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeeHeadGroupResponse feeHeadGroupResponse) {
                invoke2(feeHeadGroupResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FeeHeadGroupResponse feeHeadGroupResponse) {
                FeeViewModel.this.getFeeHeadResponse().postValue(Resource.INSTANCE.success(feeHeadGroupResponse));
            }
        };
        Consumer<? super FeeHeadGroupResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getFeesHead$lambda$4(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getFeesHead.2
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
                FeeViewModel.this.getFeeHeadResponse().postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda5
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getFeesHead$lambda$5(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFeesHead$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getFeesHead$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void submitFees(HashMap<String, String> feeCollection, HashMap<String, String> feeReceipt) {
        Intrinsics.checkNotNullParameter(feeCollection, "feeCollection");
        Intrinsics.checkNotNullParameter(feeReceipt, "feeReceipt");
        this.submitResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<FeeUrlResponse> singleObserveOn = this.feeRepository.submitFeesApiCall(feeCollection, feeReceipt).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<FeeUrlResponse, Unit> function1 = new Function1<FeeUrlResponse, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.submitFees.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeeUrlResponse feeUrlResponse) {
                invoke2(feeUrlResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FeeUrlResponse feeUrlResponse) {
                FeeViewModel.this.getSubmitResponse().postValue(Resource.INSTANCE.success(feeUrlResponse));
            }
        };
        Consumer<? super FeeUrlResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda8
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.submitFees$lambda$6(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.submitFees.2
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
                FeeViewModel.this.getSubmitResponse().postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda9
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.submitFees$lambda$7(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submitFees$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submitFees$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void payFees(HashMap<String, String> feeCollection, HashMap<String, String> feeReceipt) {
        Intrinsics.checkNotNullParameter(feeCollection, "feeCollection");
        Intrinsics.checkNotNullParameter(feeReceipt, "feeReceipt");
        this.payResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<FeeUrlResponse> singleObserveOn = this.feeRepository.submitFeesApiCall(feeCollection, feeReceipt).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<FeeUrlResponse, Unit> function1 = new Function1<FeeUrlResponse, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.payFees.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeeUrlResponse feeUrlResponse) {
                invoke2(feeUrlResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FeeUrlResponse feeUrlResponse) {
                FeeViewModel.this.getPayResponse().postValue(Resource.INSTANCE.success(feeUrlResponse));
            }
        };
        Consumer<? super FeeUrlResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda6
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.payFees$lambda$8(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.payFees.2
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
                FeeViewModel.this.getPayResponse().postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda7
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.payFees$lambda$9(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void payFees$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void payFees$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void paySreeChitraFees(HashMap<String, String> feeCollection, HashMap<String, String> feeReceipt, HashMap<String, String> transaction, String payment, String installment) {
        Intrinsics.checkNotNullParameter(feeCollection, "feeCollection");
        Intrinsics.checkNotNullParameter(feeReceipt, "feeReceipt");
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        Intrinsics.checkNotNullParameter(payment, "payment");
        Intrinsics.checkNotNullParameter(installment, "installment");
        this.payResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<FeeSreeChitraUrl> singleObserveOn = this.feeRepository.payFeesSreeChitraApiCall(feeCollection, feeReceipt, transaction, payment, installment).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<FeeSreeChitraUrl, Unit> function1 = new Function1<FeeSreeChitraUrl, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.paySreeChitraFees.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FeeSreeChitraUrl feeSreeChitraUrl) {
                invoke2(feeSreeChitraUrl);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FeeSreeChitraUrl feeSreeChitraUrl) {
                FeeViewModel.this.getPayFeeSreeChitraResponse().postValue(Resource.INSTANCE.success(feeSreeChitraUrl));
            }
        };
        Consumer<? super FeeSreeChitraUrl> consumer = new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.paySreeChitraFees$lambda$10(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.paySreeChitraFees.2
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
                FeeViewModel.this.getPayFeeSreeChitraResponse().postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.paySreeChitraFees$lambda$11(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paySreeChitraFees$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paySreeChitraFees$lambda$11(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<FeeResponse>> getResponse() {
        return this.feeResponse;
    }

    public final MutableLiveData<Resource<FeeHeadGroupResponse>> getHeadResponse() {
        return this.feeHeadResponse;
    }

    public final void getDashData(String hostel) {
        final String str = "cache_dash";
        String eTag = getPreference().getETag("cache_dash");
        final DashResponse dashCache = getPreference().getDashCache();
        this.dashResponse.postValue(Resource.INSTANCE.loading(dashCache));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<Response<DashResponse>> singleObserveOn = this.feeRepository.getDashApiCall(eTag).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<Response<DashResponse>, Unit> function1 = new Function1<Response<DashResponse>, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getDashData.1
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
                        FeeViewModel.this.getPreference().saveETag(str, str2);
                    }
                    if (dashResponseBody != null) {
                        FeeViewModel.this.getPreference().setDashCache(dashResponseBody);
                        FeeViewModel.this.getDashResponse().postValue(Resource.INSTANCE.success(dashResponseBody));
                        return;
                    }
                    return;
                }
                if (iCode == 304) {
                    if (dashCache != null) {
                        FeeViewModel.this.getDashResponse().postValue(Resource.INSTANCE.success(dashCache));
                        return;
                    } else {
                        FeeViewModel.this.getDashResponse().postValue(Resource.INSTANCE.exception("No cache"));
                        return;
                    }
                }
                FeeViewModel.this.getDashResponse().postValue(Resource.INSTANCE.exception("Error " + response.code()));
            }
        };
        Consumer<? super Response<DashResponse>> consumer = new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda10
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getDashData$lambda$12(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel.getDashData.2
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
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.fees.payment.FeeViewModel$$ExternalSyntheticLambda11
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                FeeViewModel.getDashData$lambda$13(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDashData$lambda$12(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDashData$lambda$13(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<DashResponse>> getResponseBatchId() {
        return this.dashResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}