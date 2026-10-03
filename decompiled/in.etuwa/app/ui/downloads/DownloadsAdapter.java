package in.etuwa.app.ui.downloads;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.kernel.pdf.tagging.StandardRoles;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import com.itextpdf.svg.SvgConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.downloads.DownloadItem;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: DownloadsAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class DownloadsAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private Context context;
    private DownloadsListener listener;
    private final ArrayList<DownloadItem> items = new ArrayList<>();
    private final ArrayList<DownloadItem> filteredItems = new ArrayList<>();

    /* JADX INFO: compiled from: DownloadsAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lin/etuwa/app/ui/downloads/DownloadsAdapter$DownloadsListener;", "", "checkFileExistence", "", "fileName", "", "downloadFile", "", "url", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface DownloadsListener {
        boolean checkFileExistence(String fileName);

        void downloadFile(String url, int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.context = parent.getContext();
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_downloads, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context).inf…downloads, parent, false)");
        return new ViewHolder(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.filteredItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(List<DownloadItem> newItems) {
        Intrinsics.checkNotNullParameter(newItems, "newItems");
        this.items.clear();
        List<DownloadItem> list = newItems;
        this.items.addAll(list);
        this.filteredItems.clear();
        this.filteredItems.addAll(list);
        notifyDataSetChanged();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0069  */
    /* JADX WARN: Code duplicated, block: B:20:0x0080  */
    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    public final void filter(String query) {
        String lowerCase;
        String lowerCase2;
        String lowerCase3;
        Intrinsics.checkNotNullParameter(query, "query");
        String string = StringsKt.trim((CharSequence) query).toString();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
        String lowerCase4 = string.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        this.filteredItems.clear();
        String str = lowerCase4;
        if (str.length() == 0) {
            this.filteredItems.addAll(this.items);
        } else {
            for (DownloadItem downloadItem : this.items) {
                String documentName = downloadItem.getDocumentName();
                String str2 = "";
                if (documentName != null) {
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault()");
                    lowerCase = documentName.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    if (lowerCase == null) {
                        lowerCase = "";
                    }
                } else {
                    lowerCase = "";
                }
                String description = downloadItem.getDescription();
                if (description != null) {
                    Locale locale3 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale3, "getDefault()");
                    lowerCase2 = description.toLowerCase(locale3);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    if (lowerCase2 == null) {
                        lowerCase2 = "";
                    }
                } else {
                    lowerCase2 = "";
                }
                String purpose = downloadItem.getPurpose();
                if (purpose != null) {
                    Locale locale4 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale4, "getDefault()");
                    lowerCase3 = purpose.toLowerCase(locale4);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (lowerCase3 == null) {
                        lowerCase3 = "";
                    }
                } else {
                    lowerCase3 = "";
                }
                String requiredFor = downloadItem.getRequiredFor();
                if (requiredFor != null) {
                    Locale locale5 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale5, "getDefault()");
                    String lowerCase5 = requiredFor.toLowerCase(locale5);
                    Intrinsics.checkNotNullExpressionValue(lowerCase5, "toLowerCase(...)");
                    if (lowerCase5 != null) {
                        str2 = lowerCase5;
                    }
                }
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase2, (CharSequence) str, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) lowerCase3, (CharSequence) str, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) str2, (CharSequence) str, false, 2, (Object) null)) {
                    this.filteredItems.add(downloadItem);
                }
            }
        }
        notifyDataSetChanged();
    }

    public final void setDownloadsListener(DownloadsListener listener) {
        this.listener = listener;
    }

    public final void notifyDataChanged(int position) {
        boolean z = false;
        if (position >= 0 && position < this.filteredItems.size()) {
            z = true;
        }
        if (z) {
            notifyItemChanged(position);
        } else {
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: compiled from: DownloadsAdapter.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\r\u001a\u00020\u000eH\u0014J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lin/etuwa/app/ui/downloads/DownloadsAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/downloads/DownloadsAdapter;Landroid/view/View;)V", "btnDownload", "Lcom/google/android/material/button/MaterialButton;", "containerDesc", "containerPurpose", "tvDescription", "Landroid/widget/TextView;", "tvDocumentName", "tvPurpose", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final MaterialButton btnDownload;
        private final View containerDesc;
        private final View containerPurpose;
        final /* synthetic */ DownloadsAdapter this$0;
        private final TextView tvDescription;
        private final TextView tvDocumentName;
        private final TextView tvPurpose;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(DownloadsAdapter downloadsAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = downloadsAdapter;
            View viewFindViewById = itemView.findViewById(R.id.tv_document_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "itemView.findViewById(R.id.tv_document_name)");
            this.tvDocumentName = (TextView) viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(R.id.tv_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "itemView.findViewById(R.id.tv_description)");
            this.tvDescription = (TextView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(R.id.tv_purpose);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "itemView.findViewById(R.id.tv_purpose)");
            this.tvPurpose = (TextView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(R.id.container_description);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "itemView.findViewById(R.id.container_description)");
            this.containerDesc = viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(R.id.container_purpose);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "itemView.findViewById(R.id.container_purpose)");
            this.containerPurpose = viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(R.id.btn_download);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "itemView.findViewById(R.id.btn_download)");
            this.btnDownload = (MaterialButton) viewFindViewById6;
        }

        /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
        /* JADX WARN: Code duplicated, block: B:59:0x00fc  */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            Context context;
            String string;
            super.onBind(position);
            if (position < 0 || position >= this.this$0.filteredItems.size()) {
                return;
            }
            Object obj = this.this$0.filteredItems.get(position);
            Intrinsics.checkNotNullExpressionValue(obj, "filteredItems[position]");
            DownloadItem downloadItem = (DownloadItem) obj;
            TextView textView = this.tvDocumentName;
            String documentName = downloadItem.getDocumentName();
            if (documentName == null) {
                documentName = StandardRoles.DOCUMENT;
            }
            textView.setText(documentName);
            String description = downloadItem.getDescription();
            if (!(description == null || description.length() == 0)) {
                this.containerDesc.setVisibility(0);
                this.tvDescription.setText(downloadItem.getDescription());
            } else {
                this.containerDesc.setVisibility(8);
            }
            String purpose = downloadItem.getPurpose();
            if (!(purpose == null || purpose.length() == 0)) {
                this.containerPurpose.setVisibility(0);
                this.tvPurpose.setText(downloadItem.getPurpose());
            } else {
                this.containerPurpose.setVisibility(8);
            }
            final String url = downloadItem.getUrl();
            if (url == null) {
                url = "";
            }
            String strReplace = url.length() > 0 ? new Regex("[^A-Za-z0-9.]").replace(StringsKt.substringAfterLast$default(url, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null), "") : "";
            if (strReplace.length() > 0) {
                DownloadsListener downloadsListener = this.this$0.listener;
                if (downloadsListener != null && downloadsListener.checkFileExistence(strReplace)) {
                    this.btnDownload.setText("Open");
                    this.btnDownload.setIconResource(R.drawable.ic_download);
                } else {
                    MaterialButton materialButton = this.btnDownload;
                    context = this.this$0.context;
                    if (context != null) {
                        string = "Download";
                    } else {
                        string = "Download";
                    }
                    materialButton.setText(string);
                    this.btnDownload.setIconResource(R.drawable.ic_download);
                }
            } else {
                MaterialButton materialButton2 = this.btnDownload;
                context = this.this$0.context;
                if (context != null || (string = context.getString(R.string.download)) == null) {
                    string = "Download";
                }
                materialButton2.setText(string);
                this.btnDownload.setIconResource(R.drawable.ic_download);
            }
            MaterialButton materialButton3 = this.btnDownload;
            final DownloadsAdapter downloadsAdapter = this.this$0;
            materialButton3.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.downloads.DownloadsAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadsAdapter.ViewHolder.onBind$lambda$0(url, downloadsAdapter, position, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(String rawUrl, DownloadsAdapter this$0, int i, View view) {
            DownloadsListener downloadsListener;
            Intrinsics.checkNotNullParameter(rawUrl, "$rawUrl");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (!(rawUrl.length() > 0) || (downloadsListener = this$0.listener) == null) {
                return;
            }
            downloadsListener.downloadFile(rawUrl, i);
        }
    }
}