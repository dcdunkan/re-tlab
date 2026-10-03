package in.etuwa.app.data.model.placementsurvey;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitPlacementFeedbackRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class SubmitPlacementFeedbackRequest {

    @SerializedName("answers")
    private final List<PlacementFeedbackAnswer> answers;

    @SerializedName("survey_id")
    private final int surveyId;

    @SerializedName("training_id")
    private final int trainingId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubmitPlacementFeedbackRequest copy$default(SubmitPlacementFeedbackRequest submitPlacementFeedbackRequest, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = submitPlacementFeedbackRequest.trainingId;
        }
        if ((i3 & 2) != 0) {
            i2 = submitPlacementFeedbackRequest.surveyId;
        }
        if ((i3 & 4) != 0) {
            list = submitPlacementFeedbackRequest.answers;
        }
        return submitPlacementFeedbackRequest.copy(i, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTrainingId() {
        return this.trainingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSurveyId() {
        return this.surveyId;
    }

    public final List<PlacementFeedbackAnswer> component3() {
        return this.answers;
    }

    public final SubmitPlacementFeedbackRequest copy(int trainingId, int surveyId, List<PlacementFeedbackAnswer> answers) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        return new SubmitPlacementFeedbackRequest(trainingId, surveyId, answers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitPlacementFeedbackRequest)) {
            return false;
        }
        SubmitPlacementFeedbackRequest submitPlacementFeedbackRequest = (SubmitPlacementFeedbackRequest) other;
        return this.trainingId == submitPlacementFeedbackRequest.trainingId && this.surveyId == submitPlacementFeedbackRequest.surveyId && Intrinsics.areEqual(this.answers, submitPlacementFeedbackRequest.answers);
    }

    public int hashCode() {
        return (((this.trainingId * 31) + this.surveyId) * 31) + this.answers.hashCode();
    }

    public String toString() {
        return "SubmitPlacementFeedbackRequest(trainingId=" + this.trainingId + ", surveyId=" + this.surveyId + ", answers=" + this.answers + ")";
    }

    public SubmitPlacementFeedbackRequest(int i, int i2, List<PlacementFeedbackAnswer> answers) {
        Intrinsics.checkNotNullParameter(answers, "answers");
        this.trainingId = i;
        this.surveyId = i2;
        this.answers = answers;
    }

    public final int getTrainingId() {
        return this.trainingId;
    }

    public final int getSurveyId() {
        return this.surveyId;
    }

    public final List<PlacementFeedbackAnswer> getAnswers() {
        return this.answers;
    }
}