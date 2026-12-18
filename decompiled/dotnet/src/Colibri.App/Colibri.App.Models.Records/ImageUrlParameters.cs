namespace Colibri.App.Models.Records;

public record ImageUrlParameters(string ClaveCliente = null, string Producto = null, string CodigoAfinidad = null, string Formato = "png", bool IsSmall = false);
