package in.etuwa.app.data.repository;

import in.etuwa.app.data.model.downloads.DownloadsResponse;
import in.etuwa.app.data.network.ApiHelper;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadsRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class DownloadsRepository {
    private final ApiHelper apiHelper;

    public DownloadsRepository(ApiHelper apiHelper) {
        Intrinsics.checkNotNullParameter(apiHelper, "apiHelper");
        this.apiHelper = apiHelper;
    }

    public final Single<DownloadsResponse> getDownloadsApiCall() {
        return this.apiHelper.getDownloadsApiCall();
    }
}