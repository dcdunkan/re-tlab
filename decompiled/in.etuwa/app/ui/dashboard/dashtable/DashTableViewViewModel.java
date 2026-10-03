package in.etuwa.app.ui.dashboard.dashtable;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import in.etuwa.app.data.repository.DashRepository;
import in.etuwa.app.utils.Resource;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;

/* JADX INFO: compiled from: DashTableViewViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class DashTableViewViewModel extends ViewModel implements KoinComponent {
    private final CompositeDisposable compositeDisposable;
    private final MutableLiveData<Resource<TimeTableMonthlyNewResponse>> dailyTimeTableResponse;
    private final DashRepository homeRepository;

    public final void getDailyTimeTableData(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
    }

    public DashTableViewViewModel(DashRepository homeRepository) {
        Intrinsics.checkNotNullParameter(homeRepository, "homeRepository");
        this.homeRepository = homeRepository;
        this.compositeDisposable = new CompositeDisposable();
        this.dailyTimeTableResponse = new MutableLiveData<>();
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public final MutableLiveData<Resource<TimeTableMonthlyNewResponse>> getDailyTimeTableResponse() {
        return this.dailyTimeTableResponse;
    }
}