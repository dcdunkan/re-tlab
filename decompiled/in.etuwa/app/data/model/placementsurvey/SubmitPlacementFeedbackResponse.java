package in.etuwa.app.data.model.placementsurvey;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitPlacementFeedbackResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class SubmitPlacementFeedbackResponse {

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    private final boolean login;

    @SerializedName("message")
    private final String message;

    @SerializedName("saved_answers_count")
    private final Integer savedAnswersCount;

    @SerializedName("success")
    private final boolean success;

    public static /* synthetic */ SubmitPlacementFeedbackResponse copy$default(SubmitPlacementFeedbackResponse submitPlacementFeedbackResponse, boolean z, boolean z2, String str, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            z = submitPlacementFeedbackResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = submitPlacementFeedbackResponse.success;
        }
        if ((i & 4) != 0) {
            str = submitPlacementFeedbackResponse.message;
        }
        if ((i & 8) != 0) {
            num = submitPlacementFeedbackResponse.savedAnswersCount;
        }
        return submitPlacementFeedbackResponse.copy(z, z2, str, num);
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
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSavedAnswersCount() {
        return this.savedAnswersCount;
    }

    public final SubmitPlacementFeedbackResponse copy(boolean login, boolean success, String message, Integer savedAnswersCount) {
        return new SubmitPlacementFeedbackResponse(login, success, message, savedAnswersCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitPlacementFeedbackResponse)) {
            return false;
        }
        SubmitPlacementFeedbackResponse submitPlacementFeedbackResponse = (SubmitPlacementFeedbackResponse) other;
        return this.login == submitPlacementFeedbackResponse.login && this.success == submitPlacementFeedbackResponse.success && Intrinsics.areEqual(this.message, submitPlacementFeedbackResponse.message) && Intrinsics.areEqual(this.savedAnswersCount, submitPlacementFeedbackResponse.savedAnswersCount);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.success;
        int i2 = (i + (z2 ? 1 : z2)) * 31;
        String str = this.message;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.savedAnswersCount;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "SubmitPlacementFeedbackResponse(login=" + this.login + ", success=" + this.success + ", message=" + this.message + ", savedAnswersCount=" + this.savedAnswersCount + ")";
    }

    public SubmitPlacementFeedbackResponse(boolean z, boolean z2, String str, Integer num) {
        this.login = z;
        this.success = z2;
        this.message = str;
        this.savedAnswersCount = num;
    }

    public /* synthetic */ SubmitPlacementFeedbackResponse(boolean z, boolean z2, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : num);
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getSavedAnswersCount() {
        return this.savedAnswersCount;
    }
}