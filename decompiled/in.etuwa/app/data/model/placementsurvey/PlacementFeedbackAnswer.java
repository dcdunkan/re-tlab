package in.etuwa.app.data.model.placementsurvey;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitPlacementFeedbackRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementFeedbackAnswer {

    @SerializedName("answer_text")
    private final String answerText;

    @SerializedName("option_id")
    private final Integer optionId;

    @SerializedName("question_id")
    private final int questionId;

    public static /* synthetic */ PlacementFeedbackAnswer copy$default(PlacementFeedbackAnswer placementFeedbackAnswer, int i, Integer num, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = placementFeedbackAnswer.questionId;
        }
        if ((i2 & 2) != 0) {
            num = placementFeedbackAnswer.optionId;
        }
        if ((i2 & 4) != 0) {
            str = placementFeedbackAnswer.answerText;
        }
        return placementFeedbackAnswer.copy(i, num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getQuestionId() {
        return this.questionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getOptionId() {
        return this.optionId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAnswerText() {
        return this.answerText;
    }

    public final PlacementFeedbackAnswer copy(int questionId, Integer optionId, String answerText) {
        return new PlacementFeedbackAnswer(questionId, optionId, answerText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementFeedbackAnswer)) {
            return false;
        }
        PlacementFeedbackAnswer placementFeedbackAnswer = (PlacementFeedbackAnswer) other;
        return this.questionId == placementFeedbackAnswer.questionId && Intrinsics.areEqual(this.optionId, placementFeedbackAnswer.optionId) && Intrinsics.areEqual(this.answerText, placementFeedbackAnswer.answerText);
    }

    public int hashCode() {
        int i = this.questionId * 31;
        Integer num = this.optionId;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.answerText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "PlacementFeedbackAnswer(questionId=" + this.questionId + ", optionId=" + this.optionId + ", answerText=" + this.answerText + ")";
    }

    public PlacementFeedbackAnswer(int i, Integer num, String str) {
        this.questionId = i;
        this.optionId = num;
        this.answerText = str;
    }

    public /* synthetic */ PlacementFeedbackAnswer(int i, Integer num, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : str);
    }

    public final int getQuestionId() {
        return this.questionId;
    }

    public final Integer getOptionId() {
        return this.optionId;
    }

    public final String getAnswerText() {
        return this.answerText;
    }
}