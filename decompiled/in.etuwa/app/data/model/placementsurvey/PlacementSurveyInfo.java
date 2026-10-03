package in.etuwa.app.data.model.placementsurvey;

import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementSurveyQuestionsResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementSurveyInfo {

    @SerializedName(FirebaseAnalytics.Param.END_DATE)
    private final String endDate;

    @SerializedName(FirebaseAnalytics.Param.START_DATE)
    private final String startDate;

    @SerializedName(NotificationCompat.CATEGORY_STATUS)
    private final Integer status;

    @SerializedName("survey_id")
    private final Integer surveyId;

    public static /* synthetic */ PlacementSurveyInfo copy$default(PlacementSurveyInfo placementSurveyInfo, Integer num, Integer num2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = placementSurveyInfo.surveyId;
        }
        if ((i & 2) != 0) {
            num2 = placementSurveyInfo.status;
        }
        if ((i & 4) != 0) {
            str = placementSurveyInfo.startDate;
        }
        if ((i & 8) != 0) {
            str2 = placementSurveyInfo.endDate;
        }
        return placementSurveyInfo.copy(num, num2, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getSurveyId() {
        return this.surveyId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    public final PlacementSurveyInfo copy(Integer surveyId, Integer status, String startDate, String endDate) {
        return new PlacementSurveyInfo(surveyId, status, startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementSurveyInfo)) {
            return false;
        }
        PlacementSurveyInfo placementSurveyInfo = (PlacementSurveyInfo) other;
        return Intrinsics.areEqual(this.surveyId, placementSurveyInfo.surveyId) && Intrinsics.areEqual(this.status, placementSurveyInfo.status) && Intrinsics.areEqual(this.startDate, placementSurveyInfo.startDate) && Intrinsics.areEqual(this.endDate, placementSurveyInfo.endDate);
    }

    public int hashCode() {
        Integer num = this.surveyId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.status;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.startDate;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.endDate;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PlacementSurveyInfo(surveyId=" + this.surveyId + ", status=" + this.status + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }

    public PlacementSurveyInfo(Integer num, Integer num2, String str, String str2) {
        this.surveyId = num;
        this.status = num2;
        this.startDate = str;
        this.endDate = str2;
    }

    public final Integer getSurveyId() {
        return this.surveyId;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final String getEndDate() {
        return this.endDate;
    }
}