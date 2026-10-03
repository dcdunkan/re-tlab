package in.etuwa.app.data.model.feemedical;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeesMedResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class FeesMedResponse {
    private final ArrayList<FeesMed> fees;
    private final boolean login;
    private final String message;
    private final boolean success;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FeesMedResponse copy$default(FeesMedResponse feesMedResponse, boolean z, boolean z2, ArrayList arrayList, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = feesMedResponse.login;
        }
        if ((i & 2) != 0) {
            z2 = feesMedResponse.success;
        }
        if ((i & 4) != 0) {
            arrayList = feesMedResponse.fees;
        }
        if ((i & 8) != 0) {
            str = feesMedResponse.message;
        }
        return feesMedResponse.copy(z, z2, arrayList, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    public final ArrayList<FeesMed> component3() {
        return this.fees;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final FeesMedResponse copy(boolean login, boolean success, ArrayList<FeesMed> fees, String message) {
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(message, "message");
        return new FeesMedResponse(login, success, fees, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeesMedResponse)) {
            return false;
        }
        FeesMedResponse feesMedResponse = (FeesMedResponse) other;
        return this.login == feesMedResponse.login && this.success == feesMedResponse.success && Intrinsics.areEqual(this.fees, feesMedResponse.fees) && Intrinsics.areEqual(this.message, feesMedResponse.message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.success;
        return ((((i + (z2 ? 1 : z2)) * 31) + this.fees.hashCode()) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "FeesMedResponse(login=" + this.login + ", success=" + this.success + ", fees=" + this.fees + ", message=" + this.message + ")";
    }

    public FeesMedResponse(boolean z, boolean z2, ArrayList<FeesMed> fees, String message) {
        Intrinsics.checkNotNullParameter(fees, "fees");
        Intrinsics.checkNotNullParameter(message, "message");
        this.login = z;
        this.success = z2;
        this.fees = fees;
        this.message = message;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final ArrayList<FeesMed> getFees() {
        return this.fees;
    }

    public final String getMessage() {
        return this.message;
    }
}