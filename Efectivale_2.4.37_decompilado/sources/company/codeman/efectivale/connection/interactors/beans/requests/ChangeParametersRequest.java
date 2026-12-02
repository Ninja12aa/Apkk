package company.codeman.efectivale.connection.interactors.beans.requests;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.ChargeFrequency;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.DailyCharge;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.DaysOfCharge;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.MonthlyCharge;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class ChangeParametersRequest extends BaseBean implements Parcelable {
    public static final Parcelable.Creator<ChangeParametersRequest> CREATOR = new Parcelable.Creator<ChangeParametersRequest>() { // from class: company.codeman.efectivale.connection.interactors.beans.requests.ChangeParametersRequest.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangeParametersRequest createFromParcel(Parcel parcel) {
            return new ChangeParametersRequest(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChangeParametersRequest[] newArray(int i6) {
            return new ChangeParametersRequest[i6];
        }
    };
    private int cardType;
    private ChargeFrequency chargeFrequency;
    private String comodin;
    private String consumo24Horas;
    private int consumoDesde;
    private String consumoDiasFestivos;
    private int consumoHasta;
    private DailyCharge dailyCharge;
    private DaysOfCharge daysOfCharge;
    private String dispersionAutomatica;
    private int dispersionMonto;
    private String dispersionPeriodicidad;
    private String estacionesAutorizadas;
    private int frecuanciaOdometro;
    private String idCard;
    private String identificarEmpleado;
    private int listaEstaciones;
    private MonthlyCharge maxConsumPerCharge;
    private MonthlyCharge monthlyCharge;
    private String parDosNombre;
    private String parDosPedir;
    private String parDosValor;
    private String parTresNombre;
    private String parTresPedir;
    private String parTresValor;
    private String parUnoNombre;
    private String parUnoPedir;
    private String parUnoValor;
    private String pedirOdometro;
    private String placas;
    private boolean plateIsRequired;
    private String productoCombustible;
    private int tanqueCapacidad;
    private String tanqueSinLimite;
    private String usuario;

    public ChangeParametersRequest() {
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getCardType() {
        return this.cardType;
    }

    public ChargeFrequency getChargeFrequency() {
        return this.chargeFrequency;
    }

    public String getComodin() {
        return this.comodin;
    }

    public String getConsumo24Horas() {
        return this.consumo24Horas;
    }

    public int getConsumoDesde() {
        return this.consumoDesde;
    }

    public String getConsumoDiasFestivos() {
        return this.consumoDiasFestivos;
    }

    public int getConsumoHasta() {
        return this.consumoHasta;
    }

    public MonthlyCharge getConsumoMontoCarga() {
        return this.maxConsumPerCharge;
    }

    public DailyCharge getDailyCharge() {
        return this.dailyCharge;
    }

    public DaysOfCharge getDaysOfCharge() {
        return this.daysOfCharge;
    }

    public String getDispersionAutomatica() {
        return this.dispersionAutomatica;
    }

    public int getDispersionMonto() {
        return this.dispersionMonto;
    }

    public String getDispersionPeriodicidad() {
        return this.dispersionPeriodicidad;
    }

    public String getEstacionesAutorizadas() {
        return this.estacionesAutorizadas;
    }

    public int getFrecuanciaOdometro() {
        return this.frecuanciaOdometro;
    }

    public String getIdCard() {
        return this.idCard;
    }

    public String getIdentificarEmpleado() {
        return this.identificarEmpleado;
    }

    public int getListaEstaciones() {
        return this.listaEstaciones;
    }

    public MonthlyCharge getMonthlyCharge() {
        return this.monthlyCharge;
    }

    public String getParDosNombre() {
        return this.parDosNombre;
    }

    public String getParDosPedir() {
        return this.parDosPedir;
    }

    public String getParDosValor() {
        return this.parDosValor;
    }

    public String getParTresNombre() {
        return this.parTresNombre;
    }

    public String getParTresPedir() {
        return this.parTresPedir;
    }

    public String getParTresValor() {
        return this.parTresValor;
    }

    public String getParUnoNombre() {
        return this.parUnoNombre;
    }

    public String getParUnoPedir() {
        return this.parUnoPedir;
    }

    public String getParUnoValor() {
        return this.parUnoValor;
    }

    public String getPedirOdometro() {
        return this.pedirOdometro;
    }

    public String getPlacas() {
        return this.placas;
    }

    public String getProductoCombustible() {
        return this.productoCombustible;
    }

    public int getTanqueCapacidad() {
        return this.tanqueCapacidad;
    }

    public String getTanqueSinLimite() {
        return this.tanqueSinLimite;
    }

    public String getUsuario() {
        return this.usuario;
    }

    public boolean isPlateIsRequired() {
        return this.plateIsRequired;
    }

    public void setCardType(int i6) {
        this.cardType = i6;
    }

    public void setChargeFrequency(ChargeFrequency chargeFrequency) {
        this.chargeFrequency = chargeFrequency;
    }

    public void setComodin(String str) {
        this.comodin = str;
    }

    public void setConsumo24Horas(String str) {
        this.consumo24Horas = str;
    }

    public void setConsumoDesde(int i6) {
        this.consumoDesde = i6;
    }

    public void setConsumoDiasFestivos(String str) {
        this.consumoDiasFestivos = str;
    }

    public void setConsumoHasta(int i6) {
        this.consumoHasta = i6;
    }

    public void setConsumoMontoCarga(MonthlyCharge monthlyCharge) {
        this.maxConsumPerCharge = monthlyCharge;
    }

    public void setDailyCharge(DailyCharge dailyCharge) {
        this.dailyCharge = dailyCharge;
    }

    public void setDaysOfCharge(DaysOfCharge daysOfCharge) {
        this.daysOfCharge = daysOfCharge;
    }

    public void setDispersionAutomatica(String str) {
        this.dispersionAutomatica = str;
    }

    public void setDispersionMonto(int i6) {
        this.dispersionMonto = i6;
    }

    public void setDispersionPeriodicidad(String str) {
        this.dispersionPeriodicidad = str;
    }

    public void setEstacionesAutorizadas(String str) {
        this.estacionesAutorizadas = str;
    }

    public void setFrecuanciaOdometro(int i6) {
        this.frecuanciaOdometro = i6;
    }

    public void setIdCard(String str) {
        this.idCard = str;
    }

    public void setIdentificarEmpleado(String str) {
        this.identificarEmpleado = str;
    }

    public void setListaEstaciones(int i6) {
        this.listaEstaciones = i6;
    }

    public void setMonthlyCharge(MonthlyCharge monthlyCharge) {
        this.monthlyCharge = monthlyCharge;
    }

    public void setParDosNombre(String str) {
        this.parDosNombre = str;
    }

    public void setParDosPedir(String str) {
        this.parDosPedir = str;
    }

    public void setParDosValor(String str) {
        this.parDosValor = str;
    }

    public void setParTresNombre(String str) {
        this.parTresNombre = str;
    }

    public void setParTresPedir(String str) {
        this.parTresPedir = str;
    }

    public void setParTresValor(String str) {
        this.parTresValor = str;
    }

    public void setParUnoNombre(String str) {
        this.parUnoNombre = str;
    }

    public void setParUnoPedir(String str) {
        this.parUnoPedir = str;
    }

    public void setParUnoValor(String str) {
        this.parUnoValor = str;
    }

    public void setPedirOdometro(String str) {
        this.pedirOdometro = str;
    }

    public void setPlacas(String str) {
        this.placas = str;
    }

    public void setPlateIsRequired(boolean z6) {
        this.plateIsRequired = z6;
    }

    public void setProductoCombustible(String str) {
        this.productoCombustible = str;
    }

    public void setTanqueCapacidad(int i6) {
        this.tanqueCapacidad = i6;
    }

    public void setTanqueSinLimite(String str) {
        this.tanqueSinLimite = str;
    }

    public void setUsuario(String str) {
        this.usuario = str;
    }

    @Override // company.codeman.efectivale.base.BaseBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        parcel.writeInt(this.cardType);
        parcel.writeString(this.idCard);
        parcel.writeParcelable(this.dailyCharge, i6);
        parcel.writeParcelable(this.monthlyCharge, i6);
        parcel.writeParcelable(this.maxConsumPerCharge, i6);
        parcel.writeParcelable(this.daysOfCharge, i6);
        parcel.writeParcelable(this.chargeFrequency, i6);
        parcel.writeByte(this.plateIsRequired ? (byte) 1 : (byte) 0);
        parcel.writeString(this.usuario);
        parcel.writeString(this.comodin);
        parcel.writeString(this.placas);
        parcel.writeString(this.dispersionAutomatica);
        parcel.writeInt(this.dispersionMonto);
        parcel.writeString(this.dispersionPeriodicidad);
        parcel.writeString(this.consumo24Horas);
        parcel.writeInt(this.consumoDesde);
        parcel.writeInt(this.consumoHasta);
        parcel.writeString(this.consumoDiasFestivos);
        parcel.writeString(this.identificarEmpleado);
        parcel.writeString(this.pedirOdometro);
        parcel.writeString(this.productoCombustible);
        parcel.writeString(this.tanqueSinLimite);
        parcel.writeInt(this.tanqueCapacidad);
        parcel.writeString(this.estacionesAutorizadas);
        parcel.writeInt(this.listaEstaciones);
        parcel.writeInt(this.frecuanciaOdometro);
        parcel.writeString(this.parUnoPedir);
        parcel.writeString(this.parUnoNombre);
        parcel.writeString(this.parUnoValor);
        parcel.writeString(this.parDosPedir);
        parcel.writeString(this.parDosNombre);
        parcel.writeString(this.parDosValor);
        parcel.writeString(this.parTresPedir);
        parcel.writeString(this.parTresNombre);
        parcel.writeString(this.parTresValor);
    }

    protected ChangeParametersRequest(Parcel parcel) {
        this.cardType = parcel.readInt();
        this.idCard = parcel.readString();
        this.dailyCharge = (DailyCharge) parcel.readParcelable(DailyCharge.class.getClassLoader());
        this.monthlyCharge = (MonthlyCharge) parcel.readParcelable(MonthlyCharge.class.getClassLoader());
        this.maxConsumPerCharge = (MonthlyCharge) parcel.readParcelable(MonthlyCharge.class.getClassLoader());
        this.daysOfCharge = (DaysOfCharge) parcel.readParcelable(DaysOfCharge.class.getClassLoader());
        this.chargeFrequency = (ChargeFrequency) parcel.readParcelable(ChargeFrequency.class.getClassLoader());
        this.plateIsRequired = parcel.readByte() != 0;
        this.usuario = parcel.readString();
        this.comodin = parcel.readString();
        this.placas = parcel.readString();
        this.dispersionAutomatica = parcel.readString();
        this.dispersionMonto = parcel.readInt();
        this.dispersionPeriodicidad = parcel.readString();
        this.consumo24Horas = parcel.readString();
        this.consumoDesde = parcel.readInt();
        this.consumoHasta = parcel.readInt();
        this.consumoDiasFestivos = parcel.readString();
        this.identificarEmpleado = parcel.readString();
        this.pedirOdometro = parcel.readString();
        this.productoCombustible = parcel.readString();
        this.tanqueSinLimite = parcel.readString();
        this.tanqueCapacidad = parcel.readInt();
        this.estacionesAutorizadas = parcel.readString();
        this.listaEstaciones = parcel.readInt();
        this.frecuanciaOdometro = parcel.readInt();
        this.parUnoPedir = parcel.readString();
        this.parUnoNombre = parcel.readString();
        this.parUnoValor = parcel.readString();
        this.parDosPedir = parcel.readString();
        this.parDosNombre = parcel.readString();
        this.parDosValor = parcel.readString();
        this.parTresPedir = parcel.readString();
        this.parTresNombre = parcel.readString();
        this.parTresValor = parcel.readString();
    }
}
