package in.etuwa.app.ui.downloads;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.downloads.DownloadsResponse;
import in.etuwa.app.data.repository.DownloadsRepository;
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

/* JADX INFO: compiled from: DownloadsViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class DownloadsViewModel extends ViewModel {
    private final CompositeDisposable compositeDisposable;
    private final DownloadsRepository downloadsRepository;
    private final MutableLiveData<Resource<DownloadsResponse>> downloadsResponse;
    private boolean isDataLoaded;

    public DownloadsViewModel(DownloadsRepository downloadsRepository) {
        Intrinsics.checkNotNullParameter(downloadsRepository, "downloadsRepository");
        this.downloadsRepository = downloadsRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.downloadsResponse = new MutableLiveData<>();
        loadDataIfNeeded();
    }

    public final void loadDataIfNeeded() {
        if (this.isDataLoaded) {
            return;
        }
        this.isDataLoaded = true;
        getDownloads();
    }

    public final void getDownloads() {
        this.downloadsResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<DownloadsResponse> singleObserveOn = this.downloadsRepository.getDownloadsApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<DownloadsResponse, Unit> function1 = new Function1<DownloadsResponse, Unit>() { // from class: in.etuwa.app.ui.downloads.DownloadsViewModel.getDownloads.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DownloadsResponse downloadsResponse) {
                invoke2(downloadsResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DownloadsResponse downloadsResponse) {
                DownloadsViewModel.this.downloadsResponse.postValue(Resource.INSTANCE.success(downloadsResponse));
            }
        };
        Consumer<? super DownloadsResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.downloads.DownloadsViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DownloadsViewModel.getDownloads$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.downloads.DownloadsViewModel.getDownloads.2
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
                DownloadsViewModel.this.downloadsResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.downloads.DownloadsViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                DownloadsViewModel.getDownloads$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDownloads$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getDownloads$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<DownloadsResponse>> getResponse() {
        return this.downloadsResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}