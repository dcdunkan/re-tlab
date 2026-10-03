package in.etuwa.app.ui.examregistration.examsubjects.updateregister;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.examregister.ExamMessageResponse;
import in.etuwa.app.data.model.examregister.ExamPayResponse;
import in.etuwa.app.data.model.examregister.ExamSettingsFlagsResponse;
import in.etuwa.app.data.model.examregister.ExamUpdateResponse;
import in.etuwa.app.data.repository.ExamRegistrationRepository;
import in.etuwa.app.utils.AppConstant;
import in.etuwa.app.utils.Resource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UpdateRegisterViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UpdateRegisterViewModel extends ViewModel {
    private final CompositeDisposable compositeDisposable;
    private MutableLiveData<Resource<ExamPayResponse>> examPayResponse;
    private final ExamRegistrationRepository examRegistrationRepository;
    private MutableLiveData<Resource<ExamUpdateResponse>> examViewResponse;
    private MutableLiveData<Resource<ExamMessageResponse>> pioPayResponse;
    private MutableLiveData<Resource<ExamMessageResponse>> scstPayResponse;
    private MutableLiveData<Resource<ExamSettingsFlagsResponse>> settingsFlagsResponse;

    public UpdateRegisterViewModel(ExamRegistrationRepository examRegistrationRepository) {
        Intrinsics.checkNotNullParameter(examRegistrationRepository, "examRegistrationRepository");
        this.examRegistrationRepository = examRegistrationRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.examViewResponse = new MutableLiveData<>();
        this.examPayResponse = new MutableLiveData<>();
        this.pioPayResponse = new MutableLiveData<>();
        this.scstPayResponse = new MutableLiveData<>();
        this.settingsFlagsResponse = new MutableLiveData<>();
    }

    public final void getExamSettingsFlags(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.settingsFlagsResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ExamSettingsFlagsResponse> singleObserveOn = this.examRegistrationRepository.getExamSettingsFlagsApiCall(id).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ExamSettingsFlagsResponse, Unit> function1 = new Function1<ExamSettingsFlagsResponse, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getExamSettingsFlags.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExamSettingsFlagsResponse examSettingsFlagsResponse) {
                invoke2(examSettingsFlagsResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ExamSettingsFlagsResponse examSettingsFlagsResponse) {
                UpdateRegisterViewModel.this.settingsFlagsResponse.postValue(Resource.INSTANCE.success(examSettingsFlagsResponse));
            }
        };
        Consumer<? super ExamSettingsFlagsResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getExamSettingsFlags$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getExamSettingsFlags.2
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
                UpdateRegisterViewModel.this.settingsFlagsResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getExamSettingsFlags$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getExamSettingsFlags$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getExamSettingsFlags$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ExamSettingsFlagsResponse>> getSettingsFlagsResponse() {
        return this.settingsFlagsResponse;
    }

    public final void getExamDetails(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.examViewResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ExamUpdateResponse> singleObserveOn = this.examRegistrationRepository.getExamUpdateApiCall(id).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ExamUpdateResponse, Unit> function1 = new Function1<ExamUpdateResponse, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getExamDetails.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExamUpdateResponse examUpdateResponse) {
                invoke2(examUpdateResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ExamUpdateResponse examUpdateResponse) {
                UpdateRegisterViewModel.this.examViewResponse.postValue(Resource.INSTANCE.success(examUpdateResponse));
            }
        };
        Consumer<? super ExamUpdateResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda8
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getExamDetails$lambda$2(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getExamDetails.2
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
                UpdateRegisterViewModel.this.examViewResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda9
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getExamDetails$lambda$3(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getExamDetails$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getExamDetails$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ExamUpdateResponse>> getResponse() {
        return this.examViewResponse;
    }

    public final void getExamPay(Map<String, String> FeeCollection) {
        Intrinsics.checkNotNullParameter(FeeCollection, "FeeCollection");
        this.examPayResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ExamPayResponse> singleObserveOn = this.examRegistrationRepository.getExamPayUrlApiCall(FeeCollection).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ExamPayResponse, Unit> function1 = new Function1<ExamPayResponse, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getExamPay.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExamPayResponse examPayResponse) {
                invoke2(examPayResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ExamPayResponse examPayResponse) {
                UpdateRegisterViewModel.this.examPayResponse.postValue(Resource.INSTANCE.success(examPayResponse));
            }
        };
        Consumer<? super ExamPayResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda6
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getExamPay$lambda$4(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getExamPay.2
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
                UpdateRegisterViewModel.this.examPayResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda7
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getExamPay$lambda$5(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getExamPay$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getExamPay$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ExamPayResponse>> getPayResponse() {
        return this.examPayResponse;
    }

    public final void getPioPay(Map<String, String> FeeCollection) {
        Intrinsics.checkNotNullParameter(FeeCollection, "FeeCollection");
        this.pioPayResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ExamMessageResponse> singleObserveOn = this.examRegistrationRepository.getPioPayUrlApiCall(FeeCollection).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ExamMessageResponse, Unit> function1 = new Function1<ExamMessageResponse, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getPioPay.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExamMessageResponse examMessageResponse) {
                invoke2(examMessageResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ExamMessageResponse examMessageResponse) {
                UpdateRegisterViewModel.this.pioPayResponse.postValue(Resource.INSTANCE.success(examMessageResponse));
            }
        };
        Consumer<? super ExamMessageResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getPioPay$lambda$6(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getPioPay.2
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
                UpdateRegisterViewModel.this.pioPayResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getPioPay$lambda$7(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPioPay$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPioPay$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ExamMessageResponse>> getPioPayResponse() {
        return this.pioPayResponse;
    }

    public final void getScStPay(Map<String, String> FeeCollection) {
        Intrinsics.checkNotNullParameter(FeeCollection, "FeeCollection");
        this.scstPayResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ExamMessageResponse> singleObserveOn = this.examRegistrationRepository.getScStPayUrlApiCall(FeeCollection).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ExamMessageResponse, Unit> function1 = new Function1<ExamMessageResponse, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getScStPay.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExamMessageResponse examMessageResponse) {
                invoke2(examMessageResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ExamMessageResponse examMessageResponse) {
                UpdateRegisterViewModel.this.scstPayResponse.postValue(Resource.INSTANCE.success(examMessageResponse));
            }
        };
        Consumer<? super ExamMessageResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda4
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getScStPay$lambda$8(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel.getScStPay.2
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
                UpdateRegisterViewModel.this.scstPayResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.examregistration.examsubjects.updateregister.UpdateRegisterViewModel$$ExternalSyntheticLambda5
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                UpdateRegisterViewModel.getScStPay$lambda$9(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getScStPay$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getScStPay$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ExamMessageResponse>> getScStPayResponse() {
        return this.scstPayResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}