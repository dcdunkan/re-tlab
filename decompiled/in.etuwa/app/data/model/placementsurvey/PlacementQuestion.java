package in.etuwa.app.data.model.placementsurvey;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementQuestion.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementQuestion {
    private String answerText;

    @SerializedName("options")
    private final ArrayList<PlacementQuestionOption> options;

    @SerializedName("question")
    private final String question;

    @SerializedName("question_id")
    private final Integer questionId;

    @SerializedName("question_order")
    private final Integer questionOrder;
    private Integer selectedOptionId;

    @SerializedName("type")
    private final Integer type;

    @SerializedName("type_text")
    private final String typeText;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getQuestionId() {
        return this.questionId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getQuestion() {
        return this.question;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTypeText() {
        return this.typeText;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getQuestionOrder() {
        return this.questionOrder;
    }

    public final ArrayList<PlacementQuestionOption> component6() {
        return this.options;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Integer getSelectedOptionId() {
        return this.selectedOptionId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAnswerText() {
        return this.answerText;
    }

    public final PlacementQuestion copy(Integer questionId, String question, Integer type, String typeText, Integer questionOrder, ArrayList<PlacementQuestionOption> options, Integer selectedOptionId, String answerText) {
        return new PlacementQuestion(questionId, question, type, typeText, questionOrder, options, selectedOptionId, answerText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementQuestion)) {
            return false;
        }
        PlacementQuestion placementQuestion = (PlacementQuestion) other;
        return Intrinsics.areEqual(this.questionId, placementQuestion.questionId) && Intrinsics.areEqual(this.question, placementQuestion.question) && Intrinsics.areEqual(this.type, placementQuestion.type) && Intrinsics.areEqual(this.typeText, placementQuestion.typeText) && Intrinsics.areEqual(this.questionOrder, placementQuestion.questionOrder) && Intrinsics.areEqual(this.options, placementQuestion.options) && Intrinsics.areEqual(this.selectedOptionId, placementQuestion.selectedOptionId) && Intrinsics.areEqual(this.answerText, placementQuestion.answerText);
    }

    public int hashCode() {
        Integer num = this.questionId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.question;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.type;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.typeText;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.questionOrder;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        ArrayList<PlacementQuestionOption> arrayList = this.options;
        int iHashCode6 = (iHashCode5 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Integer num4 = this.selectedOptionId;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.answerText;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PlacementQuestion(questionId=" + this.questionId + ", question=" + this.question + ", type=" + this.type + ", typeText=" + this.typeText + ", questionOrder=" + this.questionOrder + ", options=" + this.options + ", selectedOptionId=" + this.selectedOptionId + ", answerText=" + this.answerText + ")";
    }

    public PlacementQuestion(Integer num, String str, Integer num2, String str2, Integer num3, ArrayList<PlacementQuestionOption> arrayList, Integer num4, String str3) {
        this.questionId = num;
        this.question = str;
        this.type = num2;
        this.typeText = str2;
        this.questionOrder = num3;
        this.options = arrayList;
        this.selectedOptionId = num4;
        this.answerText = str3;
    }

    public /* synthetic */ PlacementQuestion(Integer num, String str, Integer num2, String str2, Integer num3, ArrayList arrayList, Integer num4, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, str, num2, str2, num3, (i & 32) != 0 ? null : arrayList, (i & 64) != 0 ? null : num4, (i & 128) != 0 ? null : str3);
    }

    public final Integer getQuestionId() {
        return this.questionId;
    }

    public final String getQuestion() {
        return this.question;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getTypeText() {
        return this.typeText;
    }

    public final Integer getQuestionOrder() {
        return this.questionOrder;
    }

    public final ArrayList<PlacementQuestionOption> getOptions() {
        return this.options;
    }

    public final Integer getSelectedOptionId() {
        return this.selectedOptionId;
    }

    public final void setSelectedOptionId(Integer num) {
        this.selectedOptionId = num;
    }

    public final String getAnswerText() {
        return this.answerText;
    }

    public final void setAnswerText(String str) {
        this.answerText = str;
    }
}