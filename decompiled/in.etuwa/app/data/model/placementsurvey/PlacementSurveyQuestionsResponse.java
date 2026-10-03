package in.etuwa.app.data.model.placementsurvey;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementSurveyQuestionsResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementSurveyQuestionsResponse {

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    private final boolean login;

    @SerializedName("questions")
    private final ArrayList<PlacementQuestion> questions;

    @SerializedName("submitted")
    private final Boolean submitted;

    @SerializedName("success")
    private final boolean success;

    @SerializedName("survey")
    private final PlacementSurveyInfo survey;

    @SerializedName("training")
    private final PlacementTrainingInfo training;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlacementSurveyQuestionsResponse copy$default(PlacementSurveyQuestionsResponse placementSurveyQuestionsResponse, boolean z, boolean z2, Boolean bool, PlacementTrainingInfo placementTrainingInfo, PlacementSurveyInfo placementSurveyInfo, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            z = placementSurveyQuestionsResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = placementSurveyQuestionsResponse.success;
        }
        boolean z3 = z2;
        if ((i & 4) != 0) {
            bool = placementSurveyQuestionsResponse.submitted;
        }
        Boolean bool2 = bool;
        if ((i & 8) != 0) {
            placementTrainingInfo = placementSurveyQuestionsResponse.training;
        }
        PlacementTrainingInfo placementTrainingInfo2 = placementTrainingInfo;
        if ((i & 16) != 0) {
            placementSurveyInfo = placementSurveyQuestionsResponse.survey;
        }
        PlacementSurveyInfo placementSurveyInfo2 = placementSurveyInfo;
        if ((i & 32) != 0) {
            arrayList = placementSurveyQuestionsResponse.questions;
        }
        return placementSurveyQuestionsResponse.copy(z, z3, bool2, placementTrainingInfo2, placementSurveyInfo2, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getSubmitted() {
        return this.submitted;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PlacementTrainingInfo getTraining() {
        return this.training;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PlacementSurveyInfo getSurvey() {
        return this.survey;
    }

    public final ArrayList<PlacementQuestion> component6() {
        return this.questions;
    }

    public final PlacementSurveyQuestionsResponse copy(boolean login, boolean success, Boolean submitted, PlacementTrainingInfo training, PlacementSurveyInfo survey, ArrayList<PlacementQuestion> questions) {
        return new PlacementSurveyQuestionsResponse(login, success, submitted, training, survey, questions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementSurveyQuestionsResponse)) {
            return false;
        }
        PlacementSurveyQuestionsResponse placementSurveyQuestionsResponse = (PlacementSurveyQuestionsResponse) other;
        return this.login == placementSurveyQuestionsResponse.login && this.success == placementSurveyQuestionsResponse.success && Intrinsics.areEqual(this.submitted, placementSurveyQuestionsResponse.submitted) && Intrinsics.areEqual(this.training, placementSurveyQuestionsResponse.training) && Intrinsics.areEqual(this.survey, placementSurveyQuestionsResponse.survey) && Intrinsics.areEqual(this.questions, placementSurveyQuestionsResponse.questions);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.success;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        Boolean bool = this.submitted;
        int iHashCode = (i2 + (bool == null ? 0 : bool.hashCode())) * 31;
        PlacementTrainingInfo placementTrainingInfo = this.training;
        int iHashCode2 = (iHashCode + (placementTrainingInfo == null ? 0 : placementTrainingInfo.hashCode())) * 31;
        PlacementSurveyInfo placementSurveyInfo = this.survey;
        int iHashCode3 = (iHashCode2 + (placementSurveyInfo == null ? 0 : placementSurveyInfo.hashCode())) * 31;
        ArrayList<PlacementQuestion> arrayList = this.questions;
        return iHashCode3 + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "PlacementSurveyQuestionsResponse(login=" + this.login + ", success=" + this.success + ", submitted=" + this.submitted + ", training=" + this.training + ", survey=" + this.survey + ", questions=" + this.questions + ")";
    }

    public PlacementSurveyQuestionsResponse(boolean z, boolean z2, Boolean bool, PlacementTrainingInfo placementTrainingInfo, PlacementSurveyInfo placementSurveyInfo, ArrayList<PlacementQuestion> arrayList) {
        this.login = z;
        this.success = z2;
        this.submitted = bool;
        this.training = placementTrainingInfo;
        this.survey = placementSurveyInfo;
        this.questions = arrayList;
    }

    public /* synthetic */ PlacementSurveyQuestionsResponse(boolean z, boolean z2, Boolean bool, PlacementTrainingInfo placementTrainingInfo, PlacementSurveyInfo placementSurveyInfo, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : placementTrainingInfo, (i & 16) != 0 ? null : placementSurveyInfo, (i & 32) != 0 ? null : arrayList);
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final Boolean getSubmitted() {
        return this.submitted;
    }

    public final PlacementTrainingInfo getTraining() {
        return this.training;
    }

    public final PlacementSurveyInfo getSurvey() {
        return this.survey;
    }

    public final ArrayList<PlacementQuestion> getQuestions() {
        return this.questions;
    }
}