package com.axsosacademy.firstproject.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.axsosacademy.firstproject.models.Team;
import com.axsosacademy.firstproject.repositeries.TeamRepository;

@Service
public class TeamService {

	private final TeamRepository teamRepo;
	public TeamService(TeamRepository teamRepo) {
		this.teamRepo=teamRepo;
	}
	
	public void createTeam(Team team) {
		
		teamRepo.save(team);
	}
	
	public List<Team> showAll() {
		return (List<Team>) teamRepo.findAll();
	}

}
