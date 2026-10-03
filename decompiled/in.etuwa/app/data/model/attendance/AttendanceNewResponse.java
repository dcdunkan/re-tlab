package in.etuwa.app.data.model.attendance;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AttendanceNewResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AttendanceNewResponse {
    private final String _etag;
    private final ArrayList<AttendanceNew> attends;

    public AttendanceNewResponse(ArrayList<AttendanceNew> attends, String _etag) {
        Intrinsics.checkNotNullParameter(attends, "attends");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.attends = attends;
        this._etag = _etag;
    }

    public final ArrayList<AttendanceNew> getAttends() {
        return this.attends;
    }

    public final String get_etag() {
        return this._etag;
    }
}