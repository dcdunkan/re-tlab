package in.etuwa.app.data.model.placementsurvey;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementSurveyQuestionsResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementTrainingInfo {

    @SerializedName("training_date")
    private final String trainingDate;

    @SerializedName("training_end_date")
    private final String trainingEndDate;

    @SerializedName("training_id")
    private final Integer trainingId;

    @SerializedName("training_name")
    private final String trainingName;

    public static /* synthetic */ PlacementTrainingInfo copy$default(PlacementTrainingInfo placementTrainingInfo, Integer num, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            num = placementTrainingInfo.trainingId;
        }
        if ((i & 2) != 0) {
            str = placementTrainingInfo.trainingName;
        }
        if ((i & 4) != 0) {
            str2 = placementTrainingInfo.trainingDate;
        }
        if ((i & 8) != 0) {
            str3 = placementTrainingInfo.trainingEndDate;
        }
        return placementTrainingInfo.copy(num, str, str2, str3);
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

    public final PlacementTrainingInfo copy(Integer trainingId, String trainingName, String trainingDate, String trainingEndDate) {
        return new PlacementTrainingInfo(trainingId, trainingName, trainingDate, trainingEndDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementTrainingInfo)) {
            return false;
        }
        PlacementTrainingInfo placementTrainingInfo = (PlacementTrainingInfo) other;
        return Intrinsics.areEqual(this.trainingId, placementTrainingInfo.trainingId) && Intrinsics.areEqual(this.trainingName, placementTrainingInfo.trainingName) && Intrinsics.areEqual(this.trainingDate, placementTrainingInfo.trainingDate) && Intrinsics.areEqual(this.trainingEndDate, placementTrainingInfo.trainingEndDate);
    }

    public int hashCode() {
        Integer num = this.trainingId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.trainingName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.trainingDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.trainingEndDate;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PlacementTrainingInfo(trainingId=" + this.trainingId + ", trainingName=" + this.trainingName + ", trainingDate=" + this.trainingDate + ", trainingEndDate=" + this.trainingEndDate + ")";
    }

    public PlacementTrainingInfo(Integer num, String str, String str2, String str3) {
        this.trainingId = num;
        this.trainingName = str;
        this.trainingDate = str2;
        this.trainingEndDate = str3;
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
}