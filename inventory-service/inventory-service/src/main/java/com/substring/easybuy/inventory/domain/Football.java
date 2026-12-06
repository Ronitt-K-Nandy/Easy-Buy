package com.substring.easybuy.inventory.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class Football {


	private int footballId;

	private String FootballTeamName;

	private int noOfTrophies;

	private String FootballRemarks;
}
