package devPilot.backend.service;

import org.springframework.security.crypto.encrypt.TextEncryptor;
import org.springframework.stereotype.Service;

import devPilot.backend.repository.UserRepo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
	
	public final UserRepo repo;
	
	public final TextEncryptor textEncryptor;

}
