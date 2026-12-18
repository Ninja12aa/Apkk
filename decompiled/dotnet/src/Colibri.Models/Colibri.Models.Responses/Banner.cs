using System;
using Colibri.Models.Enums;

namespace Colibri.Models.Responses;

public class Banner
{
	public int BannerId { get; set; }

	public string Description { get; set; }

	public BannerContentType BannerContentTypeId { get; set; }

	public string ContentTypeDescription { get; set; }

	public string ContentUrl { get; set; }

	public DateTimeOffset ActivationDate { get; set; }

	public DateTimeOffset ExpirationDate { get; set; }

	public BannerFrequencyType BannerFrequencyTypeId { get; set; }

	public string FrequencyTypeDescription { get; set; }

	public int MaximumFrequency { get; set; }

	public BannerStatus BannerStatusId { get; set; }

	public string StatusDescription { get; set; }
}
