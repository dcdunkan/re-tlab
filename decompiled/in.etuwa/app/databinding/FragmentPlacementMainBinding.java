package in.etuwa.app.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;
import in.etuwa.app.R;
import in.etuwa.app.ui.placement.main.PlacementMainViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPlacementMainBinding extends ViewDataBinding {
    public final AppBarLayout appBarLayout;

    @Bindable
    protected PlacementMainViewModel mPlacementMainViewModel;
    public final ViewPager placementPager;
    public final TabLayout tabs;

    public abstract void setPlacementMainViewModel(PlacementMainViewModel placementMainViewModel);

    protected FragmentPlacementMainBinding(Object _bindingComponent, View _root, int _localFieldCount, AppBarLayout appBarLayout, ViewPager placementPager, TabLayout tabs) {
        super(_bindingComponent, _root, _localFieldCount);
        this.appBarLayout = appBarLayout;
        this.placementPager = placementPager;
        this.tabs = tabs;
    }

    public PlacementMainViewModel getPlacementMainViewModel() {
        return this.mPlacementMainViewModel;
    }

    public static FragmentPlacementMainBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot) {
        return inflate(inflater, root, attachToRoot, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPlacementMainBinding inflate(LayoutInflater inflater, ViewGroup root, boolean attachToRoot, Object component) {
        return (FragmentPlacementMainBinding) ViewDataBinding.inflateInternal(inflater, R.layout.fragment_placement_main, root, attachToRoot, component);
    }

    public static FragmentPlacementMainBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPlacementMainBinding inflate(LayoutInflater inflater, Object component) {
        return (FragmentPlacementMainBinding) ViewDataBinding.inflateInternal(inflater, R.layout.fragment_placement_main, null, false, component);
    }

    public static FragmentPlacementMainBinding bind(View view) {
        return bind(view, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    public static FragmentPlacementMainBinding bind(View view, Object component) {
        return (FragmentPlacementMainBinding) bind(component, view, R.layout.fragment_placement_main);
    }
}