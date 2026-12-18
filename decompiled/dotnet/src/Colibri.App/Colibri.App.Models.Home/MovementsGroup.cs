using System;
using System.Collections.Generic;
using System.Runtime.InteropServices;

namespace Colibri.App.Models.Home;

public class MovementsGroup : List<Movement>
{
	public string Date { get; private set; }

	public IList<Movement> Items { get; }

	public MovementsGroup(string date, List<Movement> movements)
		: base((IEnumerable<Movement>)movements)
	{
		Date = date;
		int count = movements.Count;
		List<Movement> list = new List<Movement>(count);
		CollectionsMarshal.SetCount(list, count);
		Span<Movement> span = CollectionsMarshal.AsSpan(list);
		int num = 0;
		Span<Movement> span2 = CollectionsMarshal.AsSpan(movements);
		span2.CopyTo(span.Slice(num, span2.Length));
		num += span2.Length;
		Items = list;
	}
}
