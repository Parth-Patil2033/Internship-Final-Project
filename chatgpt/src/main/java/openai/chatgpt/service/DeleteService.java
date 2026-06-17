package openai.chatgpt.service;

import java.io.IOException;
import java.sql.SQLException;

public interface DeleteService {
	void deleteEmployee() throws SQLException, IOException;
}
