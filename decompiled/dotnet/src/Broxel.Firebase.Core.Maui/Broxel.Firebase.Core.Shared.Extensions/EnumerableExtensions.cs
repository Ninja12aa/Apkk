using System;
using System.Collections.Generic;
using System.Linq;
using Broxel.Firebase.Core.Shared.Utils;

namespace Broxel.Firebase.Core.Shared.Extensions;

public static class EnumerableExtensions
{
	public static bool SequenceEqualSafe<T>(this IEnumerable<T>? @this, IEnumerable<T>? other, Func<T, T, bool> comparer)
	{
		if (@this == null && other == null)
		{
			return true;
		}
		if (@this == null)
		{
			return false;
		}
		if (other == null)
		{
			return false;
		}
		return @this.SequenceEqual(other, comparer);
	}

	public static bool SequenceEqual<T>(this IEnumerable<T> source, IEnumerable<T> other, Func<T, T, bool>? comparer)
	{
		if (comparer != null)
		{
			return source.SequenceEqual(other, new FuncEqualityComparer<T>(comparer));
		}
		return source.SequenceEqual(other);
	}
}
