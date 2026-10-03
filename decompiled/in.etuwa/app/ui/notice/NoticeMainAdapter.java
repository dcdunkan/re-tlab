package in.etuwa.app.ui.notice;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import at.blogc.android.views.ExpandableTextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.button.MaterialButton;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.noticeboard.Notice;
import in.etuwa.app.helper.EmptyViewHolder;
import in.etuwa.app.ui.base.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: NoticeMainAdapter.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NoticeMainAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    private NoticeListener listener;
    private final ArrayList<Notice> notices = new ArrayList<>();
    private final List<String> accentColors = CollectionsKt.listOf((Object[]) new String[]{"#545996", "#1D9E75", "#BA7517"});

    /* JADX INFO: compiled from: NoticeMainAdapter.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lin/etuwa/app/ui/notice/NoticeMainAdapter$NoticeListener;", "", "checkFileExistence", "", "fileName", "", "downloadFile", "", "url", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface NoticeListener {
        boolean checkFileExistence(String fileName);

        void downloadFile(String url, int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_notice, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "from(parent.context)\n   …ow_notice, parent, false)");
            return new ViewHolder(this, viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_empty_view, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate2, "from(parent.context)\n   …mpty_view, parent, false)");
        return new EmptyViewHolder(viewInflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.notices.isEmpty()) {
            return this.notices.size();
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return !this.notices.isEmpty() ? 1 : 0;
    }

    /* JADX INFO: compiled from: NoticeMainAdapter.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u0016\u0010\u0005\u001a\n \u0006*\u0004\u0018\u00010\u00030\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0006*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \u0006*\u0004\u0018\u00010\u000e0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0006*\u0004\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0006*\u0004\u0018\u00010\u00110\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0012\u001a\n \u0006*\u0004\u0018\u00010\u00130\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lin/etuwa/app/ui/notice/NoticeMainAdapter$ViewHolder;", "Lin/etuwa/app/ui/base/BaseViewHolder;", "itemView", "Landroid/view/View;", "(Lin/etuwa/app/ui/notice/NoticeMainAdapter;Landroid/view/View;)V", "accentBar", "kotlin.jvm.PlatformType", "by", "Landroid/widget/TextView;", "content", "Lat/blogc/android/views/ExpandableTextView;", "heading", "time", "toggleChevron", "Landroid/widget/ImageView;", "toggleLabel", "toggleRow", "Landroid/widget/LinearLayout;", "viewBtn", "Lcom/google/android/material/button/MaterialButton;", "clear", "", "onBind", CommonCssConstants.POSITION, "", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class ViewHolder extends BaseViewHolder {
        private final View accentBar;
        private final TextView by;
        private final ExpandableTextView content;
        private final TextView heading;
        final /* synthetic */ NoticeMainAdapter this$0;
        private final TextView time;
        private final ImageView toggleChevron;
        private final TextView toggleLabel;
        private final LinearLayout toggleRow;
        private final MaterialButton viewBtn;

        @Override // in.etuwa.app.ui.base.BaseViewHolder
        protected void clear() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(NoticeMainAdapter noticeMainAdapter, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.this$0 = noticeMainAdapter;
            this.accentBar = itemView.findViewById(R.id.view_accent_bar);
            this.heading = (TextView) itemView.findViewById(R.id.notice_heading);
            this.content = (ExpandableTextView) itemView.findViewById(R.id.notice_content);
            this.toggleRow = (LinearLayout) itemView.findViewById(R.id.topic_toggle);
            this.toggleLabel = (TextView) itemView.findViewById(R.id.toggle_label);
            this.toggleChevron = (ImageView) itemView.findViewById(R.id.toggle_chevron);
            this.time = (TextView) itemView.findViewById(R.id.notice_date);
            this.by = (TextView) itemView.findViewById(R.id.notice_create);
            this.viewBtn = (MaterialButton) itemView.findViewById(R.id.view_btn_hr);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x01ac A[Catch: Exception -> 0x01ee, TryCatch #0 {Exception -> 0x01ee, blocks: (B:3:0x000d, B:6:0x0062, B:8:0x006c, B:10:0x00c4, B:11:0x00c9, B:13:0x00fd, B:15:0x0105, B:18:0x0115, B:20:0x011d, B:28:0x012c, B:30:0x013c, B:38:0x0155, B:49:0x01e1, B:39:0x015e, B:41:0x0165, B:43:0x016d, B:47:0x0176, B:48:0x01ac, B:7:0x0069), top: B:54:0x000d }] */
        @Override // in.etuwa.app.ui.base.BaseViewHolder
        public void onBind(final int position) {
            String strReplace;
            String strSubstringAfterLast$default;
            super.onBind(position);
            try {
                Object obj = this.this$0.notices.get(position);
                Intrinsics.checkNotNullExpressionValue(obj, "notices[position]");
                final Notice notice = (Notice) obj;
                this.accentBar.setBackgroundColor(Color.parseColor((String) this.this$0.accentColors.get(position % this.this$0.accentColors.size())));
                this.heading.setText(notice.getHeading());
                String content = notice.getContent();
                ExpandableTextView expandableTextView = this.content;
                boolean z = false;
                String str = "";
                if (StringsKt.contains$default((CharSequence) content, (CharSequence) "&nbsp;", false, 2, (Object) null)) {
                    strReplace = StringsKt.replace(content, "&nbsp;", "", true);
                } else {
                    strReplace = content;
                }
                expandableTextView.setText(strReplace);
                this.time.setText("Date: " + notice.getCreatedTime());
                this.by.setText(notice.getCreateBy());
                this.content.setAnimationDuration(350L);
                this.content.setInterpolator(new OvershootInterpolator());
                this.content.setExpandInterpolator(new OvershootInterpolator());
                this.content.setCollapseInterpolator(new OvershootInterpolator());
                if (this.content.isExpanded()) {
                    this.content.collapse();
                }
                this.toggleLabel.setText("Read more");
                this.toggleChevron.setRotation(0.0f);
                this.toggleRow.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.notice.NoticeMainAdapter$ViewHolder$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        NoticeMainAdapter.ViewHolder.onBind$lambda$0(this.f$0, view);
                    }
                });
                Log.e("DOC_CHECK", "doc = " + notice.getDocument());
                String document = notice.getDocument();
                if (document != null && (strSubstringAfterLast$default = StringsKt.substringAfterLast$default(document, RemoteSettings.FORWARD_SLASH_STRING, (String) null, 2, (Object) null)) != null) {
                    String strReplace2 = new Regex("[^A-Za-z0-9.]").replace(strSubstringAfterLast$default, "");
                    if (strReplace2 != null) {
                        str = strReplace2;
                    }
                }
                String document2 = notice.getDocument();
                boolean z2 = !(document2 == null || StringsKt.isBlank(document2));
                boolean z3 = StringsKt.contains((CharSequence) notice.getContent(), (CharSequence) "ATTACHED", true) || StringsKt.contains((CharSequence) notice.getContent(), (CharSequence) "attachment", true);
                if (z2 || z3) {
                    this.viewBtn.setVisibility(0);
                    if (z2) {
                        NoticeListener noticeListener = this.this$0.listener;
                        if (noticeListener != null && noticeListener.checkFileExistence(str)) {
                            z = true;
                        }
                        if (z) {
                            this.viewBtn.setText("Open");
                            this.viewBtn.setIconResource(R.drawable.ic_eye);
                            this.viewBtn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#E1F5EE")));
                            this.viewBtn.setTextColor(Color.parseColor("#0F6E56"));
                            this.viewBtn.setIconTint(ColorStateList.valueOf(Color.parseColor("#0F6E56")));
                        } else {
                            this.viewBtn.setText("Download");
                            this.viewBtn.setIconResource(R.drawable.ic_download);
                            this.viewBtn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#545996")));
                            this.viewBtn.setTextColor(Color.parseColor("#FFFFFF"));
                            this.viewBtn.setIconTint(ColorStateList.valueOf(Color.parseColor("#FFFFFF")));
                        }
                    } else {
                        this.viewBtn.setText("Download");
                        this.viewBtn.setIconResource(R.drawable.ic_download);
                        this.viewBtn.setBackgroundTintList(ColorStateList.valueOf(Color.parseColor("#545996")));
                        this.viewBtn.setTextColor(Color.parseColor("#FFFFFF"));
                        this.viewBtn.setIconTint(ColorStateList.valueOf(Color.parseColor("#FFFFFF")));
                    }
                } else {
                    this.viewBtn.setVisibility(8);
                }
                MaterialButton materialButton = this.viewBtn;
                final NoticeMainAdapter noticeMainAdapter = this.this$0;
                materialButton.setOnClickListener(new View.OnClickListener() { // from class: in.etuwa.app.ui.notice.NoticeMainAdapter$ViewHolder$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        NoticeMainAdapter.ViewHolder.onBind$lambda$1(notice, noticeMainAdapter, position, this, view);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$0(ViewHolder this$0, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (this$0.content.isExpanded()) {
                this$0.content.collapse();
                this$0.toggleLabel.setText("Read more");
                this$0.toggleChevron.animate().rotation(0.0f).setDuration(250L).start();
            } else {
                this$0.content.expand();
                this$0.toggleLabel.setText("Show less");
                this$0.toggleChevron.animate().rotation(180.0f).setDuration(250L).start();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBind$lambda$1(Notice notice, NoticeMainAdapter this$0, int i, ViewHolder this$1, View view) {
            Intrinsics.checkNotNullParameter(notice, "$notice");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            String document = notice.getDocument();
            if (!(document == null || StringsKt.isBlank(document))) {
                NoticeListener noticeListener = this$0.listener;
                if (noticeListener != null) {
                    noticeListener.downloadFile(notice.getDocument(), i);
                    return;
                }
                return;
            }
            Toast.makeText(this$1.itemView.getContext(), "No document available", 0).show();
        }
    }

    public final void setNoticeListener(NoticeFragment context) {
        this.listener = context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.onBind(position);
    }

    public final void addItems(ArrayList<Notice> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.notices.clear();
        this.notices.addAll(list);
        notifyDataSetChanged();
    }
}