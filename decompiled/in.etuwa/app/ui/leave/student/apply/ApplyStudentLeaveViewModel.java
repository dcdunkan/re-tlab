package in.etuwa.app.ui.leave.student.apply;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.leave.student.ApplyStudentLeaveResponse;
import in.etuwa.app.data.repository.LeaveRepository;
import in.etuwa.app.utils.AppConstant;
import in.etuwa.app.utils.Resource;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.net.SocketTimeoutException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApplyStudentLeaveViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApplyStudentLeaveViewModel extends ViewModel {
    private MutableLiveData<Resource<ApplyStudentLeaveResponse>> applyResponse;
    private final CompositeDisposable compositeDisposable;
    private final LeaveRepository leaveRepository;

    public ApplyStudentLeaveViewModel(LeaveRepository leaveRepository) {
        Intrinsics.checkNotNullParameter(leaveRepository, "leaveRepository");
        this.leaveRepository = leaveRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.applyResponse = new MutableLiveData<>();
    }

    public final void applyLeave(String startDate, String endDate, String reason, String type) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(type, "type");
        this.applyResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<ApplyStudentLeaveResponse> singleObserveOn = this.leaveRepository.applyStudentLeaveApiCall(startDate, endDate, reason, type).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<ApplyStudentLeaveResponse, Unit> function1 = new Function1<ApplyStudentLeaveResponse, Unit>() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveViewModel.applyLeave.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ApplyStudentLeaveResponse applyStudentLeaveResponse) {
                invoke2(applyStudentLeaveResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ApplyStudentLeaveResponse applyStudentLeaveResponse) {
                ApplyStudentLeaveViewModel.this.applyResponse.postValue(Resource.INSTANCE.success(applyStudentLeaveResponse));
            }
        };
        Consumer<? super ApplyStudentLeaveResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ApplyStudentLeaveViewModel.applyLeave$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveViewModel.applyLeave.2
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
                    ApplyStudentLeaveViewModel.this.applyResponse.postValue(Resource.INSTANCE.exception("Time out. Please try again."));
                    return;
                }
                MutableLiveData mutableLiveData = ApplyStudentLeaveViewModel.this.applyResponse;
                Resource.Companion companion = Resource.INSTANCE;
                String message = th.getMessage();
                if (message == null) {
                    message = AppConstant.ERROR_MSG;
                }
                mutableLiveData.postValue(companion.exception(message));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.leave.student.apply.ApplyStudentLeaveViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                ApplyStudentLeaveViewModel.applyLeave$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyLeave$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void applyLeave$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<ApplyStudentLeaveResponse>> getResponse() {
        return this.applyResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}