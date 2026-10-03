package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import in.etuwa.app.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class DownloadsFragmentBinding extends ViewDataBinding {
    public final TextInputEditText etSearch;
    public final RecyclerView rvDownloads;
    public final SwipeRefreshLayout swipeLayout;
    public final TextInputLayout tilSearch;
    public final TextView toolbar;
    public final TextView tvEmpty;

    protected DownloadsFragmentBinding(Object _bindingComponent, View _root, int _localFieldCount, TextInputEditText etSearch, RecyclerView rvDownloads, SwipeRefreshLayout swipeLayout, TextInputLayout tilSearch, TextView toolbar, TextView tvEmpty) {
        super(_bindingComponent, _root, _localFieldCount);
        this.etSearch = etSearch;
        this.rvDownloads = rvDownloads;
        this.swipeLayout = swipeLayout;
        this.tilSearch = tilSearch;
        this.toolbar = toolbar;
        this.tvEmpty = tvEmpty;
    }

    public static DownloadsFragmentBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DownloadsFragmentBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (DownloadsFragmentBinding) ViewDataBinding.inflateInternal(inflater, R.layout.downloads_fragment, root, attachToRoot, component);
    }

    public static DownloadsFragmentBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DownloadsFragmentBinding inflate(LayoutInflater inflater, Object component) {
        return (DownloadsFragmentBinding) ViewDataBinding.inflateInternal(inflater, R.layout.downloads_fragment, null, false, component);
    }

    public static DownloadsFragmentBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static DownloadsFragmentBinding bind(View view, Object component) {
        return (DownloadsFragmentBinding) bind(component, view, R.layout.downloads_fragment);
    }
}