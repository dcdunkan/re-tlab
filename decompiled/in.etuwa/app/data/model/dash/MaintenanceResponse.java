package in.etuwa.app.data.model.dash;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MaintenanceResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class MaintenanceResponse {
    private final String _etag;
    private final String message;
    private final boolean success;

    public static /* synthetic */ MaintenanceResponse copy$default(MaintenanceResponse maintenanceResponse, boolean z, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = maintenanceResponse.success;
        }
        if ((i & 2) != 0) {
            str = maintenanceResponse.message;
        }
        if ((i & 4) != 0) {
            str2 = maintenanceResponse._etag;
        }
        return maintenanceResponse.copy(z, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String get_etag() {
        return this._etag;
    }

    public final MaintenanceResponse copy(boolean success, String message, String _etag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        return new MaintenanceResponse(success, message, _etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaintenanceResponse)) {
            return false;
        }
        MaintenanceResponse maintenanceResponse = (MaintenanceResponse) other;
        return this.success == maintenanceResponse.success && Intrinsics.areEqual(this.message, maintenanceResponse.message) && Intrinsics.areEqual(this._etag, maintenanceResponse._etag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.success;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((r0 * 31) + this.message.hashCode()) * 31) + this._etag.hashCode();
    }

    public String toString() {
        return "MaintenanceResponse(success=" + this.success + ", message=" + this.message + ", _etag=" + this._etag + ")";
    }

    public MaintenanceResponse(boolean z, String message, String _etag) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.success = z;
        this.message = message;
        this._etag = _etag;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String get_etag() {
        return this._etag;
    }
}