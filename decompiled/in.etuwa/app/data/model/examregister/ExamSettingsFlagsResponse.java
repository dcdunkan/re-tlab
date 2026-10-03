package in.etuwa.app.data.model.examregister;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.annotations.SerializedName;
import in.etuwa.app.ui.leave.student.StudentLeaveAdapter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ExamSettingsFlagsResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class ExamSettingsFlagsResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @SerializedName("exam_id")
    private final Object exam_id;

    @SerializedName(FirebaseAnalytics.Event.LOGIN)
    private final Object rawLogin;

    @SerializedName("settings")
    private final JsonElement rawSettings;

    public ExamSettingsFlagsResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ExamSettingsFlagsResponse copy$default(ExamSettingsFlagsResponse examSettingsFlagsResponse, Object obj, Object obj2, JsonElement jsonElement, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = examSettingsFlagsResponse.rawLogin;
        }
        if ((i & 2) != 0) {
            obj2 = examSettingsFlagsResponse.exam_id;
        }
        if ((i & 4) != 0) {
            jsonElement = examSettingsFlagsResponse.rawSettings;
        }
        return examSettingsFlagsResponse.copy(obj, obj2, jsonElement);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Object getRawLogin() {
        return this.rawLogin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Object getExam_id() {
        return this.exam_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JsonElement getRawSettings() {
        return this.rawSettings;
    }

    public final ExamSettingsFlagsResponse copy(Object rawLogin, Object exam_id, JsonElement rawSettings) {
        return new ExamSettingsFlagsResponse(rawLogin, exam_id, rawSettings);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExamSettingsFlagsResponse)) {
            return false;
        }
        ExamSettingsFlagsResponse examSettingsFlagsResponse = (ExamSettingsFlagsResponse) other;
        return Intrinsics.areEqual(this.rawLogin, examSettingsFlagsResponse.rawLogin) && Intrinsics.areEqual(this.exam_id, examSettingsFlagsResponse.exam_id) && Intrinsics.areEqual(this.rawSettings, examSettingsFlagsResponse.rawSettings);
    }

    public int hashCode() {
        Object obj = this.rawLogin;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.exam_id;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        JsonElement jsonElement = this.rawSettings;
        return iHashCode2 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public String toString() {
        return "ExamSettingsFlagsResponse(rawLogin=" + this.rawLogin + ", exam_id=" + this.exam_id + ", rawSettings=" + this.rawSettings + ")";
    }

    public ExamSettingsFlagsResponse(Object obj, Object obj2, JsonElement jsonElement) {
        this.rawLogin = obj;
        this.exam_id = obj2;
        this.rawSettings = jsonElement;
    }

    public /* synthetic */ ExamSettingsFlagsResponse(Object obj, Object obj2, JsonElement jsonElement, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : obj, (i & 2) != 0 ? null : obj2, (i & 4) != 0 ? null : jsonElement);
    }

    public final Object getRawLogin() {
        return this.rawLogin;
    }

    public final Object getExam_id() {
        return this.exam_id;
    }

    public final JsonElement getRawSettings() {
        return this.rawSettings;
    }

    public final boolean getLogin() {
        return INSTANCE.parseBool(this.rawLogin) || getSettings() != null;
    }

    public final ExamSettings getSettings() {
        JsonElement jsonElement = this.rawSettings;
        if (jsonElement == null || !jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject asJsonObject = this.rawSettings.getAsJsonObject();
        Companion companion = INSTANCE;
        return new ExamSettings(companion.parseJsonBool(asJsonObject.get("is_def_course_sel_enabled")), companion.parseJsonBool(asJsonObject.get("is_disclaimer_enabled")));
    }

    /* JADX INFO: compiled from: ExamSettingsFlagsResponse.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0001J\u0010\u0010\u0006\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lin/etuwa/app/data/model/examregister/ExamSettingsFlagsResponse$Companion;", "", "()V", "parseBool", "", "value", "parseJsonBool", "element", "Lcom/google/gson/JsonElement;", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean parseBool(Object value) {
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
            return !(value instanceof Number) ? !((value instanceof String) && (Intrinsics.areEqual(value, StudentLeaveAdapter.LEAVE_TYPE_ADVANCE) || StringsKt.equals((String) value, "true", true))) : ((Number) value).intValue() != 1;
        }

        public final boolean parseJsonBool(JsonElement element) {
            boolean asBoolean = false;
            if (element != null && !element.isJsonNull()) {
                try {
                    if (element.isJsonPrimitive()) {
                        JsonPrimitive asJsonPrimitive = element.getAsJsonPrimitive();
                        if (asJsonPrimitive.isBoolean()) {
                            asBoolean = asJsonPrimitive.getAsBoolean();
                        } else if (!asJsonPrimitive.isNumber() ? Intrinsics.areEqual(asJsonPrimitive.getAsString(), StudentLeaveAdapter.LEAVE_TYPE_ADVANCE) || StringsKt.equals(asJsonPrimitive.getAsString(), "true", true) : asJsonPrimitive.getAsInt() == 1) {
                            asBoolean = true;
                        }
                    }
                } catch (Exception unused) {
                }
            }
            return asBoolean;
        }
    }
}