package com.substring.easybuy.common.events;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Football {


	private int footballId;

	private String footballTeamName;

	private int noOfTrophies;

	private String footballRemarks;
}
