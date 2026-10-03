package in.etuwa.app.data.model.downloads;

import com.google.gson.annotations.SerializedName;
import com.itextpdf.kernel.xmp.PdfConst;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadItem.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* data */ class DownloadItem {

    @SerializedName("attachment_name")
    private final String attachmentName;

    @SerializedName("attachment_type")
    private final String attachmentType;

    @SerializedName(PdfConst.Description)
    private final String description;

    @SerializedName("document_name")
    private final String documentName;

    @SerializedName("id")
    private final Integer id;

    @SerializedName("purpose")
    private final String purpose;

    @SerializedName("required_for")
    private final String requiredFor;

    @SerializedName("url")
    private final String url;

    public DownloadItem() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDocumentName() {
        return this.documentName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPurpose() {
        return this.purpose;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequiredFor() {
        return this.requiredFor;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAttachmentName() {
        return this.attachmentName;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAttachmentType() {
        return this.attachmentType;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public final DownloadItem copy(Integer id, String documentName, String description, String purpose, String requiredFor, String attachmentName, String attachmentType, String url) {
        return new DownloadItem(id, documentName, description, purpose, requiredFor, attachmentName, attachmentType, url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadItem)) {
            return false;
        }
        DownloadItem downloadItem = (DownloadItem) other;
        return Intrinsics.areEqual(this.id, downloadItem.id) && Intrinsics.areEqual(this.documentName, downloadItem.documentName) && Intrinsics.areEqual(this.description, downloadItem.description) && Intrinsics.areEqual(this.purpose, downloadItem.purpose) && Intrinsics.areEqual(this.requiredFor, downloadItem.requiredFor) && Intrinsics.areEqual(this.attachmentName, downloadItem.attachmentName) && Intrinsics.areEqual(this.attachmentType, downloadItem.attachmentType) && Intrinsics.areEqual(this.url, downloadItem.url);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.documentName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.purpose;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.requiredFor;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.attachmentName;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.attachmentType;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.url;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        return "DownloadItem(id=" + this.id + ", documentName=" + this.documentName + ", description=" + this.description + ", purpose=" + this.purpose + ", requiredFor=" + this.requiredFor + ", attachmentName=" + this.attachmentName + ", attachmentType=" + this.attachmentType + ", url=" + this.url + ")";
    }

    public DownloadItem(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.id = num;
        this.documentName = str;
        this.description = str2;
        this.purpose = str3;
        this.requiredFor = str4;
        this.attachmentName = str5;
        this.attachmentType = str6;
        this.url = str7;
    }

    public /* synthetic */ DownloadItem(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : str5, (i & 64) != 0 ? null : str6, (i & 128) == 0 ? str7 : null);
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getDocumentName() {
        return this.documentName;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getPurpose() {
        return this.purpose;
    }

    public final String getRequiredFor() {
        return this.requiredFor;
    }

    public final String getAttachmentName() {
        return this.attachmentName;
    }

    public final String getAttachmentType() {
        return this.attachmentType;
    }

    public final String getUrl() {
        return this.url;
    }
}