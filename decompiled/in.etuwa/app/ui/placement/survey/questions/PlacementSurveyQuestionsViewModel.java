package in.etuwa.app.ui.placement.survey.questions;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.model.placementsurvey.PlacementSurveyQuestionsResponse;
import in.etuwa.app.data.model.placementsurvey.SubmitPlacementFeedbackRequest;
import in.etuwa.app.data.model.placementsurvey.SubmitPlacementFeedbackResponse;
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

/* JADX INFO: compiled from: PlacementSurveyQuestionsViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PlacementSurveyQuestionsViewModel extends ViewModel {
    private final CompositeDisposable compositeDisposable;
    private final PlacementSurveyRepository placementSurveyRepository;
    private final MutableLiveData<Resource<PlacementSurveyQuestionsResponse>> questionsResponse;
    private final MutableLiveData<Resource<SubmitPlacementFeedbackResponse>> submitResponse;

    public PlacementSurveyQuestionsViewModel(PlacementSurveyRepository placementSurveyRepository) {
        Intrinsics.checkNotNullParameter(placementSurveyRepository, "placementSurveyRepository");
        this.placementSurveyRepository = placementSurveyRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.questionsResponse = new MutableLiveData<>();
        this.submitResponse = new MutableLiveData<>();
    }

    public final void getPlacementSurveyQuestions(String trainingId) {
        Intrinsics.checkNotNullParameter(trainingId, "trainingId");
        this.questionsResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<PlacementSurveyQuestionsResponse> singleObserveOn = this.placementSurveyRepository.getPlacementTrainingFeedbackQuestionsApiCall(trainingId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<PlacementSurveyQuestionsResponse, Unit> function1 = new Function1<PlacementSurveyQuestionsResponse, Unit>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel.getPlacementSurveyQuestions.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PlacementSurveyQuestionsResponse placementSurveyQuestionsResponse) {
                invoke2(placementSurveyQuestionsResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PlacementSurveyQuestionsResponse placementSurveyQuestionsResponse) {
                PlacementSurveyQuestionsViewModel.this.questionsResponse.postValue(Resource.INSTANCE.success(placementSurveyQuestionsResponse));
            }
        };
        Consumer<? super PlacementSurveyQuestionsResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel$$ExternalSyntheticLambda0
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                PlacementSurveyQuestionsViewModel.getPlacementSurveyQuestions$lambda$0(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel.getPlacementSurveyQuestions.2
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
                PlacementSurveyQuestionsViewModel.this.questionsResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel$$ExternalSyntheticLambda1
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                PlacementSurveyQuestionsViewModel.getPlacementSurveyQuestions$lambda$1(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPlacementSurveyQuestions$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPlacementSurveyQuestions$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<PlacementSurveyQuestionsResponse>> getQuestionsResponse() {
        return this.questionsResponse;
    }

    public final void submitPlacementFeedback(SubmitPlacementFeedbackRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.submitResponse.postValue(Resource.INSTANCE.loading(null));
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        Single<SubmitPlacementFeedbackResponse> singleObserveOn = this.placementSurveyRepository.submitPlacementTrainingFeedbackApiCall(request).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final Function1<SubmitPlacementFeedbackResponse, Unit> function1 = new Function1<SubmitPlacementFeedbackResponse, Unit>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel.submitPlacementFeedback.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SubmitPlacementFeedbackResponse submitPlacementFeedbackResponse) {
                invoke2(submitPlacementFeedbackResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SubmitPlacementFeedbackResponse submitPlacementFeedbackResponse) {
                PlacementSurveyQuestionsViewModel.this.submitResponse.postValue(Resource.INSTANCE.success(submitPlacementFeedbackResponse));
            }
        };
        Consumer<? super SubmitPlacementFeedbackResponse> consumer = new Consumer() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel$$ExternalSyntheticLambda2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                PlacementSurveyQuestionsViewModel.submitPlacementFeedback$lambda$2(function1, obj);
            }
        };
        final Function1<Throwable, Unit> function2 = new Function1<Throwable, Unit>() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel.submitPlacementFeedback.2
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
                PlacementSurveyQuestionsViewModel.this.submitResponse.postValue(Resource.INSTANCE.exception(AppConstant.ERROR_MSG));
            }
        };
        compositeDisposable.add(singleObserveOn.subscribe(consumer, new Consumer() { // from class: in.etuwa.app.ui.placement.survey.questions.PlacementSurveyQuestionsViewModel$$ExternalSyntheticLambda3
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                PlacementSurveyQuestionsViewModel.submitPlacementFeedback$lambda$3(function2, obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submitPlacementFeedback$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void submitPlacementFeedback$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final MutableLiveData<Resource<SubmitPlacementFeedbackResponse>> getSubmitResponse() {
        return this.submitResponse;
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.compositeDisposable.dispose();
    }
}