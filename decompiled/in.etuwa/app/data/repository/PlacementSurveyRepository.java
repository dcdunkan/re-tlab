package in.etuwa.app.data.repository;

import in.etuwa.app.data.model.placementsurvey.PlacementSurveyListResponse;
import in.etuwa.app.data.model.placementsurvey.PlacementSurveyQuestionsResponse;
import in.etuwa.app.data.model.placementsurvey.SubmitPlacementFeedbackRequest;
import in.etuwa.app.data.model.placementsurvey.SubmitPlacementFeedbackResponse;
import in.etuwa.app.data.network.ApiHelper;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementSurveyRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class PlacementSurveyRepository {
    private final ApiHelper apiHelper;

    public PlacementSurveyRepository(ApiHelper apiHelper) {
        Intrinsics.checkNotNullParameter(apiHelper, "apiHelper");
        this.apiHelper = apiHelper;
    }

    public final Single<PlacementSurveyListResponse> getPlacementTrainingFeedbackListApiCall() {
        return this.apiHelper.getPlacementTrainingFeedbackListApiCall();
    }

    public final Single<PlacementSurveyQuestionsResponse> getPlacementTrainingFeedbackQuestionsApiCall(String trainingId) {
        Intrinsics.checkNotNullParameter(trainingId, "trainingId");
        return this.apiHelper.getPlacementTrainingFeedbackQuestionsApiCall(trainingId);
    }

    public final Single<SubmitPlacementFeedbackResponse> submitPlacementTrainingFeedbackApiCall(SubmitPlacementFeedbackRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.apiHelper.submitPlacementTrainingFeedbackApiCall(request);
    }
}