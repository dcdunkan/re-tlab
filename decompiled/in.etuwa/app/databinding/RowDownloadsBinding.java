package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public final class RowDownloadsBinding implements ViewBinding {
    public final MaterialButton btnDownload;
    public final LinearLayout containerDescription;
    public final LinearLayout containerPurpose;
    public final ImageView ivDocIcon;
    private final MaterialCardView rootView;
    public final TextView tvDescription;
    public final TextView tvDocumentName;
    public final TextView tvPurpose;

    private RowDownloadsBinding(MaterialCardView rootView, MaterialButton btnDownload, LinearLayout containerDescription, LinearLayout containerPurpose, ImageView ivDocIcon, TextView tvDescription, TextView tvDocumentName, TextView tvPurpose) {
        this.rootView = rootView;
        this.btnDownload = btnDownload;
        this.containerDescription = containerDescription;
        this.containerPurpose = containerPurpose;
        this.ivDocIcon = ivDocIcon;
        this.tvDescription = tvDescription;
        this.tvDocumentName = tvDocumentName;
        this.tvPurpose = tvPurpose;
    }

    @Override // androidx.viewbinding.ViewBinding
    public MaterialCardView getRoot() {
        return this.rootView;
    }

    public static RowDownloadsBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static RowDownloadsBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.row_downloads, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static RowDownloadsBinding bind(View rootView) {
        int i = R.id.btn_download;
        MaterialButton materialButton = (MaterialButton) ViewBindings.findChildViewById(rootView, i);
        if (materialButton != null) {
            i = R.id.container_description;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.container_purpose;
                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.iv_doc_icon;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.tv_description;
                        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_document_name;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tv_purpose;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    return new RowDownloadsBinding((MaterialCardView) rootView, materialButton, linearLayout, linearLayout2, imageView, textView, textView2, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}