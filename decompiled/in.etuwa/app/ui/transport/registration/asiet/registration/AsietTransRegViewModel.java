package in.etuwa.app.ui.transport.registration.asiet.registration;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.hostel.asiet.HostelAsietRegisterViewResponse;
import in.etuwa.app.data.model.transportpalai.registration.RegisterSucessResponse;
import in.etuwa.app.data.repository.TransportRepository;
import in.etuwa.app.utils.AppConstant;
import in.etuwa.app.utils.Resource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AsietTransRegViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsietTransRegViewModel extends ViewModel {
    private MutableLiveData<Resource<RegisterSucessResponse>> addResponse;
    private final CompositeDisposable compositeDisposable;
    private MutableLiveData<Resource<HostelAsietRegisterViewResponse>> historyResponse;
    private final TransportRepository transportRepository;

    public AsietTransRegViewModel(TransportRepository transportRepository) {
        Intrinsics.checkNotNullParameter(transportRepository, "transportRepository");
        this.transportRepository = transportRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.addResponse = new MutableLiveData<>();
        this.historyResponse = new MutableLiveData<>();
    }

    public final void addTransportReg(String id, String exactPoint, String date) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(exactPoint, "exactPoint");
        Intrinsics.checkNotNullParameter(date, "date");
        this.addResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<RegisterSucessResponse> singleObserveOn = this.transportRepository.addAsietTransRegApiCall(id, exactPoint, date).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<RegisterSucessResponse, Unit> function1 = new Function1<RegisterSucessResponse, Unit>() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel.addTransportReg.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(RegisterSucessResponse registerSucessResponse) {
                invoke2(registerSucessResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(RegisterSucessResponse registerSucessResponse) {
                AsietTransRegViewModel.this.addResponse.postValue(Resource.INSTANCE.success(registerSucessResponse));
            }
        };
        Consumer<? super RegisterSucessResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AsietTransRegViewModel.addTransportReg$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel.addTransportReg.2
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
                AsietTransRegViewModel.this.addResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AsietTransRegViewModel.addTransportReg$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTransportReg$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addTransportReg$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<RegisterSucessResponse>> getAddResponse() {
        return this.addResponse;
    }

    public final void getRegHistory() {
        this.historyResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<HostelAsietRegisterViewResponse> singleObserveOn = this.transportRepository.getAsietTransportRegistrationUrl().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<HostelAsietRegisterViewResponse, Unit> function1 = new Function1<HostelAsietRegisterViewResponse, Unit>() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel.getRegHistory.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HostelAsietRegisterViewResponse hostelAsietRegisterViewResponse) {
                invoke2(hostelAsietRegisterViewResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HostelAsietRegisterViewResponse hostelAsietRegisterViewResponse) {
                AsietTransRegViewModel.this.historyResponse.postValue(Resource.INSTANCE.success(hostelAsietRegisterViewResponse));
            }
        };
        Consumer<? super HostelAsietRegisterViewResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AsietTransRegViewModel.getRegHistory$lambda$2(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel.getRegHistory.2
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
                AsietTransRegViewModel.this.historyResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.transport.registration.asiet.registration.AsietTransRegViewModel$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                AsietTransRegViewModel.getRegHistory$lambda$3(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRegHistory$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRegHistory$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<HostelAsietRegisterViewResponse>> getResponse() {
        return this.historyResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}