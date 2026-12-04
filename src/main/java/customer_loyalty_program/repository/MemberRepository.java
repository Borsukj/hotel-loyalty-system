package customer_loyalty_program.repository;

import customer_loyalty_program.model.Member;

import java.util.List;
import java.util.Optional;

/**
 * Defines the interface for managing members.
 * Provides methods for adding, updating, retrieving and deleting members.
 */

public interface MemberRepository {

    /** Saves a new member and returns it with its generated id.*/
    Member create(Member member);

    /** Returns the member with the given id, or an empty Optional if not found.*/
    Optional<Member> findById(Long id);

    /** Returns all members.*/
    List<Member> findAll();

    /** Updates the given member and returns true if successful.*/
    boolean update(Member member);

    /** Removes the member with the given id and returns true if successful.*/
    boolean deleteById(Long id);

}
