package company.codeman.efectivale.connection.interactors.beans.responses;

import androidx.annotation.Keep;
import company.codeman.efectivale.base.BaseBean;
import company.codeman.efectivale.base.BaseResponse;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.ChargeFrequency;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.DailyCharge;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.DaysOfCharge;
import company.codeman.efectivale.navigations.home.administratorscards.beans.changeparameters.MonthlyCharge;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Keep
/* loaded from: classes.dex */
public class GetParametersResponse extends BaseResponse {
    private BodyDataGetParameters data;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class BodyDataGetParameters extends BaseBean {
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
        private int idCard;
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

        public BodyDataGetParameters() {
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

        public int getIdCard() {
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

        public void setIdCard(int i6) {
            this.idCard = i6;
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
    }

    public BodyDataGetParameters getData() {
        return this.data;
    }

    public void setData(BodyDataGetParameters bodyDataGetParameters) {
        this.data = bodyDataGetParameters;
    }
}
