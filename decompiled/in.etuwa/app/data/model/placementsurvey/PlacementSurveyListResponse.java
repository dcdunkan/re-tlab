package in.etuwa.app.data.model.placementsurvey;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlacementSurveyListResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class PlacementSurveyListResponse {

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    private final boolean login;

    @SerializedName("message")
    private final String message;

    @SerializedName("success")
    private final boolean success;

    @SerializedName("surveys")
    private final ArrayList<PlacementSurveyItem> surveys;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlacementSurveyListResponse copy$default(PlacementSurveyListResponse placementSurveyListResponse, boolean z, boolean z2, String str, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            z = placementSurveyListResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = placementSurveyListResponse.success;
        }
        if ((i & 4) != 0) {
            str = placementSurveyListResponse.message;
        }
        if ((i & 8) != 0) {
            arrayList = placementSurveyListResponse.surveys;
        }
        return placementSurveyListResponse.copy(z, z2, str, arrayList);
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

    public final ArrayList<PlacementSurveyItem> component4() {
        return this.surveys;
    }

    public final PlacementSurveyListResponse copy(boolean login, boolean success, String message, ArrayList<PlacementSurveyItem> surveys) {
        return new PlacementSurveyListResponse(login, success, message, surveys);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlacementSurveyListResponse)) {
            return false;
        }
        PlacementSurveyListResponse placementSurveyListResponse = (PlacementSurveyListResponse) other;
        return this.login == placementSurveyListResponse.login && this.success == placementSurveyListResponse.success && Intrinsics.areEqual(this.message, placementSurveyListResponse.message) && Intrinsics.areEqual(this.surveys, placementSurveyListResponse.surveys);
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
        ArrayList<PlacementSurveyItem> arrayList = this.surveys;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "PlacementSurveyListResponse(login=" + this.login + ", success=" + this.success + ", message=" + this.message + ", surveys=" + this.surveys + ")";
    }

    public PlacementSurveyListResponse(boolean z, boolean z2, String str, ArrayList<PlacementSurveyItem> arrayList) {
        this.login = z;
        this.success = z2;
        this.message = str;
        this.surveys = arrayList;
    }

    public /* synthetic */ PlacementSurveyListResponse(boolean z, boolean z2, String str, ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : arrayList);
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

    public final ArrayList<PlacementSurveyItem> getSurveys() {
        return this.surveys;
    }
}