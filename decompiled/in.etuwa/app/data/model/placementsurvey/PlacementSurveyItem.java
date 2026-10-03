package in.etuwa.app.data.model.placementsurvey;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementSurveyItem.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementSurveyItem {

    @SerializedName("is_submitted")
    private final Boolean isSubmitted;

    @SerializedName("question_count")
    private final Integer questionCount;

    @SerializedName("survey_id")
    private final Integer surveyId;

    @SerializedName("training_date")
    private final String trainingDate;

    @SerializedName("training_end_date")
    private final String trainingEndDate;

    @SerializedName("training_id")
    private final Integer trainingId;

    @SerializedName("training_name")
    private final String trainingName;

    public static /* synthetic */ PlacementSurveyItem copy$default(PlacementSurveyItem placementSurveyItem, Integer num, String str, String str2, String str3, Integer num2, Integer num3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            num = placementSurveyItem.trainingId;
        }
        if ((i & 2) != 0) {
            str = placementSurveyItem.trainingName;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = placementSurveyItem.trainingDate;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            str3 = placementSurveyItem.trainingEndDate;
        }
        String str6 = str3;
        if ((i & 16) != 0) {
            num2 = placementSurveyItem.surveyId;
        }
        Integer num4 = num2;
        if ((i & 32) != 0) {
            num3 = placementSurveyItem.questionCount;
        }
        Integer num5 = num3;
        if ((i & 64) != 0) {
            bool = placementSurveyItem.isSubmitted;
        }
        return placementSurveyItem.copy(num, str4, str5, str6, num4, num5, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getTrainingId() {
        return this.trainingId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTrainingName() {
        return this.trainingName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTrainingDate() {
        return this.trainingDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTrainingEndDate() {
        return this.trainingEndDate;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getSurveyId() {
        return this.surveyId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getQuestionCount() {
        return this.questionCount;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getIsSubmitted() {
        return this.isSubmitted;
    }

    public final PlacementSurveyItem copy(Integer trainingId, String trainingName, String trainingDate, String trainingEndDate, Integer surveyId, Integer questionCount, Boolean isSubmitted) {
        return new PlacementSurveyItem(trainingId, trainingName, trainingDate, trainingEndDate, surveyId, questionCount, isSubmitted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementSurveyItem)) {
            return false;
        }
        PlacementSurveyItem placementSurveyItem = (PlacementSurveyItem) other;
        return Intrinsics.areEqual(this.trainingId, placementSurveyItem.trainingId) && Intrinsics.areEqual(this.trainingName, placementSurveyItem.trainingName) && Intrinsics.areEqual(this.trainingDate, placementSurveyItem.trainingDate) && Intrinsics.areEqual(this.trainingEndDate, placementSurveyItem.trainingEndDate) && Intrinsics.areEqual(this.surveyId, placementSurveyItem.surveyId) && Intrinsics.areEqual(this.questionCount, placementSurveyItem.questionCount) && Intrinsics.areEqual(this.isSubmitted, placementSurveyItem.isSubmitted);
    }

    public int hashCode() {
        Integer num = this.trainingId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.trainingName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.trainingDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trainingEndDate;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.surveyId;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.questionCount;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool = this.isSubmitted;
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "PlacementSurveyItem(trainingId=" + this.trainingId + ", trainingName=" + this.trainingName + ", trainingDate=" + this.trainingDate + ", trainingEndDate=" + this.trainingEndDate + ", surveyId=" + this.surveyId + ", questionCount=" + this.questionCount + ", isSubmitted=" + this.isSubmitted + ")";
    }

    public PlacementSurveyItem(Integer num, String str, String str2, String str3, Integer num2, Integer num3, Boolean bool) {
        this.trainingId = num;
        this.trainingName = str;
        this.trainingDate = str2;
        this.trainingEndDate = str3;
        this.surveyId = num2;
        this.questionCount = num3;
        this.isSubmitted = bool;
    }

    public final Integer getTrainingId() {
        return this.trainingId;
    }

    public final String getTrainingName() {
        return this.trainingName;
    }

    public final String getTrainingDate() {
        return this.trainingDate;
    }

    public final String getTrainingEndDate() {
        return this.trainingEndDate;
    }

    public final Integer getSurveyId() {
        return this.surveyId;
    }

    public final Integer getQuestionCount() {
        return this.questionCount;
    }

    public final Boolean isSubmitted() {
        return this.isSubmitted;
    }
}