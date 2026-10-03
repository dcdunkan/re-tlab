package in.etuwa.app.data.model.calendar;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CalendarResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class CalendarResponse {
    private final String _etag;
    private final ArrayList<Birthday> birthday;

    @SerializedName(Constants.ScionAnalytics.MessageType.DATA_MESSAGE)
    @Expose
    private final ArrayList<Calendar> data;

    @SerializedName(Constants.IPC_BUNDLE_KEY_SEND_ERROR)
    @Expose
    private final String error;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    @Expose
    private final boolean login;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarResponse copy$default(CalendarResponse calendarResponse, boolean z, ArrayList arrayList, ArrayList arrayList2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = calendarResponse.login;
        }
        if ((i & 2) != 0) {
            arrayList = calendarResponse.data;
        }
        ArrayList arrayList3 = arrayList;
        if ((i & 4) != 0) {
            arrayList2 = calendarResponse.birthday;
        }
        ArrayList arrayList4 = arrayList2;
        if ((i & 8) != 0) {
            str = calendarResponse.error;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            str2 = calendarResponse._etag;
        }
        return calendarResponse.copy(z, arrayList3, arrayList4, str3, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getLogin() {
        return this.login;
    }

    public final ArrayList<Calendar> component2() {
        return this.data;
    }

    public final ArrayList<Birthday> component3() {
        return this.birthday;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String get_etag() {
        return this._etag;
    }

    public final CalendarResponse copy(boolean login, ArrayList<Calendar> data, ArrayList<Birthday> birthday, String error, String _etag) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        return new CalendarResponse(login, data, birthday, error, _etag);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarResponse)) {
            return false;
        }
        CalendarResponse calendarResponse = (CalendarResponse) other;
        return this.login == calendarResponse.login && Intrinsics.areEqual(this.data, calendarResponse.data) && Intrinsics.areEqual(this.birthday, calendarResponse.birthday) && Intrinsics.areEqual(this.error, calendarResponse.error) && Intrinsics.areEqual(this._etag, calendarResponse._etag);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z = this.login;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((((((r0 * 31) + this.data.hashCode()) * 31) + this.birthday.hashCode()) * 31) + this.error.hashCode()) * 31) + this._etag.hashCode();
    }

    public String toString() {
        return "CalendarResponse(login=" + this.login + ", data=" + this.data + ", birthday=" + this.birthday + ", error=" + this.error + ", _etag=" + this._etag + ")";
    }

    public CalendarResponse(boolean z, ArrayList<Calendar> data, ArrayList<Birthday> birthday, String error, String _etag) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(birthday, "birthday");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(_etag, "_etag");
        this.login = z;
        this.data = data;
        this.birthday = birthday;
        this.error = error;
        this._etag = _etag;
    }

    public final boolean getLogin() {
        return this.login;
    }

    public final ArrayList<Calendar> getData() {
        return this.data;
    }

    public final ArrayList<Birthday> getBirthday() {
        return this.birthday;
    }

    public final String getError() {
        return this.error;
    }

    public final String get_etag() {
        return this._etag;
    }
}