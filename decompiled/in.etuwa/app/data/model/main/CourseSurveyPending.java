package in.etuwa.app.data.model.main;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CourseSurveyPending.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class CourseSurveyPending {
    private final String _etag;
    private final boolean coursesurvey_status;

    public static /* synthetic */ CourseSurveyPending copy$default(CourseSurveyPending courseSurveyPending, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = courseSurveyPending.coursesurvey_status;
        }
        if ((i & 2) != 0) {
            str = courseSurveyPending._etag;
        }
        return courseSurveyPending.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCoursesurvey_status() {
        return this.coursesurvey_status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String get_etag() {
        return this._etag;
    }

    public final CourseSurveyPending copy(boolean coursesurvey_status, String _etag) {
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        return new CourseSurveyPending(coursesurvey_status, _etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CourseSurveyPending)) {
            return false;
        }
        CourseSurveyPending courseSurveyPending = (CourseSurveyPending) other;
        return this.coursesurvey_status == courseSurveyPending.coursesurvey_status && Intrinsics.areEqual(this._etag, courseSurveyPending._etag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.coursesurvey_status;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this._etag.hashCode();
    }

    public String toString() {
        return "CourseSurveyPending(coursesurvey_status=" + this.coursesurvey_status + ", _etag=" + this._etag + ")";
    }

    public CourseSurveyPending(boolean z, String _etag) {
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.coursesurvey_status = z;
        this._etag = _etag;
    }

    public final boolean getCoursesurvey_status() {
        return this.coursesurvey_status;
    }

    public final String get_etag() {
        return this._etag;
    }
}