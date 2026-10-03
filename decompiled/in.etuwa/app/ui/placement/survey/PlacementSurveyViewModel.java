package in.etuwa.app.ui.placement.survey;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.placementsurvey.PlacementSurveyListResponse;
import in.etuwa.app.data.repository.PlacementSurveyRepository;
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

/* JADX INFO: compiled from: PlacementSurveyViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PlacementSurveyViewModel extends ViewModel {
    private final CompositeDisposable compositeDisposable;
    private boolean isDataLoaded;
    private final PlacementSurveyRepository placementSurveyRepository;
    private final MutableLiveData<Resource<PlacementSurveyListResponse>> surveyListResponse;

    public PlacementSurveyViewModel(PlacementSurveyRepository placementSurveyRepository) {
        Intrinsics.checkNotNullParameter(placementSurveyRepository, "placementSurveyRepository");
        this.placementSurveyRepository = placementSurveyRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.surveyListResponse = new MutableLiveData<>();
        loadDataIfNeeded();
    }

    public final void loadDataIfNeeded() {
        if (this.isDataLoaded) {
            return;
        }
        this.isDataLoaded = true;
        getPlacementSurveyList();
    }

    public final void getPlacementSurveyList() {
        this.surveyListResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<PlacementSurveyListResponse> singleObserveOn = this.placementSurveyRepository.getPlacementTrainingFeedbackListApiCall().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<PlacementSurveyListResponse, Unit> function1 = new Function1<PlacementSurveyListResponse, Unit>() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyViewModel.getPlacementSurveyList.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PlacementSurveyListResponse placementSurveyListResponse) {
                invoke2(placementSurveyListResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PlacementSurveyListResponse placementSurveyListResponse) {
                PlacementSurveyViewModel.this.surveyListResponse.postValue(Resource.INSTANCE.success(placementSurveyListResponse));
            }
        };
        Consumer<? super PlacementSurveyListResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                PlacementSurveyViewModel.getPlacementSurveyList$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyViewModel.getPlacementSurveyList.2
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
                PlacementSurveyViewModel.this.surveyListResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.placement.survey.PlacementSurveyViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                PlacementSurveyViewModel.getPlacementSurveyList$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPlacementSurveyList$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPlacementSurveyList$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<PlacementSurveyListResponse>> getResponse() {
        return this.surveyListResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}