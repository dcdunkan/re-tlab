package in.etuwa.app.data.model.placementsurvey;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementQuestion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementQuestionOption {

    @SerializedName("option_id")
    private final Integer optionId;

    @SerializedName("option_order")
    private final Integer optionOrder;

    @SerializedName("option_text")
    private final String optionText;

    public static /* synthetic */ PlacementQuestionOption copy$default(PlacementQuestionOption placementQuestionOption, Integer num, String str, Integer num2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = placementQuestionOption.optionId;
        }
        if ((i & 2) != 0) {
            str = placementQuestionOption.optionText;
        }
        if ((i & 4) != 0) {
            num2 = placementQuestionOption.optionOrder;
        }
        return placementQuestionOption.copy(num, str, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getOptionId() {
        return this.optionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOptionText() {
        return this.optionText;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getOptionOrder() {
        return this.optionOrder;
    }

    public final PlacementQuestionOption copy(Integer optionId, String optionText, Integer optionOrder) {
        return new PlacementQuestionOption(optionId, optionText, optionOrder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementQuestionOption)) {
            return false;
        }
        PlacementQuestionOption placementQuestionOption = (PlacementQuestionOption) other;
        return Intrinsics.areEqual(this.optionId, placementQuestionOption.optionId) && Intrinsics.areEqual(this.optionText, placementQuestionOption.optionText) && Intrinsics.areEqual(this.optionOrder, placementQuestionOption.optionOrder);
    }

    public int hashCode() {
        Integer num = this.optionId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.optionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.optionOrder;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "PlacementQuestionOption(optionId=" + this.optionId + ", optionText=" + this.optionText + ", optionOrder=" + this.optionOrder + ")";
    }

    public PlacementQuestionOption(Integer num, String str, Integer num2) {
        this.optionId = num;
        this.optionText = str;
        this.optionOrder = num2;
    }

    public final Integer getOptionId() {
        return this.optionId;
    }

    public final String getOptionText() {
        return this.optionText;
    }

    public final Integer getOptionOrder() {
        return this.optionOrder;
    }
}