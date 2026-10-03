package in.etuwa.app.data.repository;

import in.etuwa.app.data.model.Semester;
import in.etuwa.app.data.model.attendance.AttendanceDayRequest;
import in.etuwa.app.data.model.attendance.AttendanceDayResponse;
import in.etuwa.app.data.model.attendance.AttendanceNewResponse;
import in.etuwa.app.data.model.attendance.AttendanceRequest;
import in.etuwa.app.data.model.attendance.AttendanceRequestNew;
import in.etuwa.app.data.model.attendance.AttendanceResponse;
import in.etuwa.app.data.network.ApiHelper;
import io.reactivex.Single;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: compiled from: AttendanceRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class AttendanceRepository {
    private final ApiHelper apiHelper;

    public AttendanceRepository(ApiHelper apiHelper) {
        Intrinsics.checkNotNullParameter(apiHelper, "apiHelper");
        this.apiHelper = apiHelper;
    }

    public final Single<ArrayList<Semester>> getSemestersApiCall() {
        return this.apiHelper.getSemestersApiCall();
    }

    public final Single<Response<AttendanceResponse>> getAttendanceWithETag(String etag, AttendanceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.apiHelper.getAttendanceBySubjectApiCall(etag, request);
    }

    public final Single<Response<AttendanceNewResponse>> getAttendanceByDayNewApiCall(String etag, AttendanceRequestNew request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.apiHelper.getAttendanceByDayNewApiCall(etag, request);
    }

    public final Single<Response<AttendanceDayResponse>> getAttendanceByDayApiCall(String etag, AttendanceDayRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return this.apiHelper.getAttendanceByDayApiCall(etag, request);
    }
}