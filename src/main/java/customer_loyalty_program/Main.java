package customer_loyalty_program;

import customer_loyalty_program.database.DbConnector;
import customer_loyalty_program.model.Member;
import customer_loyalty_program.repository.JdbcMemberRepository;
import customer_loyalty_program.repository.MemberRepository;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Temporary demo that runs each MemberRepository operation and prints the result.
 */
public class Main {

    public static void main(String[] args){
        //Check the database connection first
        try (Connection connection = DbConnector.getConnection()) {
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        MemberRepository repository = new JdbcMemberRepository();

        //1. Create. The email includes the time as email must be unique.
        Member member = new Member(null, "Jakub", "Borsuk",
                "jakub." + System.currentTimeMillis() + "@example.com", "07000000001", 0);
        repository.create(member);
        System.out.println("1. Created member with id: " + member.getId());

        // 2. Find by id
        System.out.println("2. Found by id: "
                + repository.findById(member.getId()).map(Member::getEmail).orElse("not found"));

        // 3. List all
        System.out.println("3. Total members: " + repository.findAll().size());

        // 4. Update the phone number, then read it back to prove it changed
        member.setPhoneNumber("07999999999");
        System.out.println("4. Updated: " + repository.update(member));
        System.out.println("   New phone number: "
                + repository.findById(member.getId()).map(Member::getPhoneNumber).orElse("not found"));

        // 5. Delete, then check that the member is gone
        System.out.println("5. Deleted: " + repository.deleteById(member.getId()));
        System.out.println("   Still exists? " + repository.findById(member.getId()).isPresent());
    }
}
