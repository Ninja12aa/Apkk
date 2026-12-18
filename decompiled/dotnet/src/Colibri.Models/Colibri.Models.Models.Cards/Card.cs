using System;
using Colibri.Models.Models.Products;

namespace Colibri.Models.Models.Cards;

public class Card
{
	public string Token { get; set; }

	public string ExpirationDate { get; set; }

	public string Alias { get; set; }

	public string Masked { get; set; }

	public string MaskedShort { get; set; }

	public Processor Processor { get; set; }

	public CardStatus CardStatus { get; set; }

	public Product Product { get; set; }

	public string WildCard { get; set; }

	public string CardGroupDescription { get; set; }

	public DateTime? PayingDate { get; set; }

	public DateTime? LastPayingDate { get; set; }

	public string NominationName { get; set; }

	public string TitularName { get; set; }

	public int CanChangeEmail { get; set; }

	public int CanChangePhoneNumber { get; set; }

	public int CardDetailVisibility { get; set; }

	public string CustomerKey { get; set; }

	public string EncryptedToken { get; set; }

	public string NominationFolio { get; set; }
}
