package in.etuwa.app.data.model.main;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: POSurveyPending.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class POSurveyPending {
    private final String _etag;
    private final boolean posurvey_status;

    public static /* synthetic */ POSurveyPending copy$default(POSurveyPending pOSurveyPending, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = pOSurveyPending.posurvey_status;
        }
        if ((i & 2) != 0) {
            str = pOSurveyPending._etag;
        }
        return pOSurveyPending.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getPosurvey_status() {
        return this.posurvey_status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String get_etag() {
        return this._etag;
    }

    public final POSurveyPending copy(boolean posurvey_status, String _etag) {
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        return new POSurveyPending(posurvey_status, _etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof POSurveyPending)) {
            return false;
        }
        POSurveyPending pOSurveyPending = (POSurveyPending) other;
        return this.posurvey_status == pOSurveyPending.posurvey_status && Intrinsics.areEqual(this._etag, pOSurveyPending._etag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.posurvey_status;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this._etag.hashCode();
    }

    public String toString() {
        return "POSurveyPending(posurvey_status=" + this.posurvey_status + ", _etag=" + this._etag + ")";
    }

    public POSurveyPending(boolean z, String _etag) {
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.posurvey_status = z;
        this._etag = _etag;
    }

    public final boolean getPosurvey_status() {
        return this.posurvey_status;
    }

    public final String get_etag() {
        return this._etag;
    }
}