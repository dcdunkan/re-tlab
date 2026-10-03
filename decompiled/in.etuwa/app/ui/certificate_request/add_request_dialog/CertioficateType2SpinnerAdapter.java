package in.etuwa.app.ui.certificate_request.add_request_dialog;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.itextpdf.styledxmlparser.css.CommonCssConstants;
import in.etuwa.app.R;
import in.etuwa.app.data.model.certificaterequest.CertificateType2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CertioficateType2SpinnerAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class CertioficateType2SpinnerAdapter extends BaseAdapter {
    private AppCompatActivity activity;
    private ArrayList<CertificateType2> items;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public CertioficateType2SpinnerAdapter(AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.items = new ArrayList<>();
    }

    /* JADX INFO: compiled from: CertioficateType2SpinnerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lin/etuwa/app/ui/certificate_request/add_request_dialog/CertioficateType2SpinnerAdapter$ViewHolder;", "", CommonCssConstants.ROW, "Landroid/view/View;", "(Landroid/view/View;)V", "certificateType", "Landroid/widget/TextView;", "getCertificateType", "()Landroid/widget/TextView;", "setCertificateType", "(Landroid/widget/TextView;)V", "app_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class ViewHolder {
        private TextView certificateType;

        public ViewHolder(View view) {
            this.certificateType = view != null ? (TextView) view.findViewById(R.id.certificate_type) : null;
        }

        public final TextView getCertificateType() {
            return this.certificateType;
        }

        public final void setCertificateType(TextView textView) {
            this.certificateType = textView;
        }
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            Object systemService = this.activity.getSystemService("layout_inflater");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            convertView = ((LayoutInflater) systemService).inflate(R.layout.layout_certificate_type_list, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(convertView, "inflater.inflate(R.layou…tificate_type_list, null)");
            viewHolder = new ViewHolder(convertView);
            convertView.setTag(viewHolder);
        } else {
            Object tag = convertView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type in.etuwa.app.ui.certificate_request.add_request_dialog.CertioficateType2SpinnerAdapter.ViewHolder");
            viewHolder = (ViewHolder) tag;
        }
        CertificateType2 certificateType2 = this.items.get(position);
        Intrinsics.checkNotNullExpressionValue(certificateType2, "items[position]");
        CertificateType2 certificateType3 = certificateType2;
        TextView certificateType = viewHolder.getCertificateType();
        if (certificateType != null) {
            certificateType.setText(certificateType3.getName());
        }
        return convertView;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        CertificateType2 certificateType2 = this.items.get(position);
        Intrinsics.checkNotNullExpressionValue(certificateType2, "items[position]");
        return certificateType2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.items.size();
    }

    public final void addItems(ArrayList<CertificateType2> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.items.clear();
        this.items.addAll(list);
        notifyDataSetChanged();
    }

    public final CertificateType2 getType(int position) {
        CertificateType2 certificateType2 = this.items.get(position);
        Intrinsics.checkNotNullExpressionValue(certificateType2, "items[position]");
        return certificateType2;
    }
}