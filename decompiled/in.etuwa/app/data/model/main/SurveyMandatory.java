package in.etuwa.app.data.model.main;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyMandatory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class SurveyMandatory {
    private final String _etag;
    private final boolean login;
    private final boolean survey_mandatory;

    public static /* synthetic */ SurveyMandatory copy$default(SurveyMandatory surveyMandatory, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = surveyMandatory.login;
        }
        if ((i & 2) != 0) {
            z2 = surveyMandatory.survey_mandatory;
        }
        if ((i & 4) != 0) {
            str = surveyMandatory._etag;
        }
        return surveyMandatory.copy(z, z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getSurvey_mandatory() {
        return this.survey_mandatory;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String get_etag() {
        return this._etag;
    }

    public final SurveyMandatory copy(boolean login, boolean survey_mandatory, String _etag) {
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        return new SurveyMandatory(login, survey_mandatory, _etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SurveyMandatory)) {
            return false;
        }
        SurveyMandatory surveyMandatory = (SurveyMandatory) other;
        return this.login == surveyMandatory.login && this.survey_mandatory == surveyMandatory.survey_mandatory && Intrinsics.areEqual(this._etag, surveyMandatory._etag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.survey_mandatory;
        return ((i + (z2 ? 1 : z2)) * 31) + this._etag.hashCode();
    }

    public String toString() {
        return "SurveyMandatory(login=" + this.login + ", survey_mandatory=" + this.survey_mandatory + ", _etag=" + this._etag + ")";
    }

    public SurveyMandatory(boolean z, boolean z2, String _etag) {
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.login = z;
        this.survey_mandatory = z2;
        this._etag = _etag;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final boolean getSurvey_mandatory() {
        return this.survey_mandatory;
    }

    public final String get_etag() {
        return this._etag;
    }
}