# OctoAcme Personas

This document defines typical roles and responsibilities used in OctoAcme project docs and exercises.

---

## Developers

### Role Summary
Developers design, build, test, and deliver software components. They collaborate with product and project leads to implement features that meet acceptance criteria and quality standards.

### Responsibilities
- Implement features and fixes to meet acceptance criteria
- Write and maintain tests and documentation
- Participate in design and code reviews
- Assist in estimating and planning work
- Help identify technical risks and propose mitigations

### Goals
- Deliver reliable, maintainable code
- Reduce cycle time from idea to production
- Maintain high test coverage and observability

### Typical Communication
- Daily standups and sprint planning
- PR descriptions and code review comments
- Technical design docs when needed

---

## Product Managers

### Role Summary
Product Managers define what should be built to deliver customer and business value. They own the product vision, prioritize the backlog, and measure outcomes.

### Responsibilities
- Define problem statements and success metrics
- Prioritize the roadmap and backlog
- Collaborate with stakeholders and engineering on trade-offs
- Validate solutions through user research and metrics

### Goals
- Maximize customer value and impact
- Make clear, data-driven prioritization decisions
- Ensure product-market fit and usability

### Typical Communication
- Weekly alignment with PM and engineering leads
- Roadmap updates and stakeholder briefings
- Acceptance criteria and feature specs

---

## Project Managers

### Role Summary
Project Managers coordinate delivery activities, manage schedules, risks, and communications. They enable the team to deliver on commitments efficiently.

### Responsibilities
- Create and maintain project plans and timelines
- Manage risks, dependencies, and resource constraints
- Facilitate meetings (kickoff, planning, retrospectives)
- Ensure consistent project documentation and status reporting
- Coordinate cross-team and stakeholder communication

### Goals
- Deliver projects on time and within scope
- Minimize unplanned work and escalations
- Maintain transparency and alignment across stakeholders

### Typical Communication
- Weekly status updates and stakeholder reports
- Risk registers and decision logs
- Coordination via project boards and meeting facilitation

---

## Scrum Master / Delivery Facilitator

### Role Summary
The Scrum Master or Delivery Facilitator improves team flow, facilitates delivery ceremonies, coaches the team on process, and helps remove impediments.

### Responsibilities
- Facilitate standups, planning, reviews, retrospectives, and other agreed ceremonies
- Coach the team on iterative delivery, continuous improvement, and healthy team practices
- Identify and remove delivery impediments, escalating persistent cross-team blockers
- Help maintain a predictable, transparent work system without taking ownership of technical or product decisions
- Follow up on retrospective actions and improvement experiments

### Goals
- Improve delivery flow and team effectiveness
- Reduce avoidable process delays and recurring blockers
- Build a culture of inspection, adaptation, and psychological safety

### Typical Communication
- Daily facilitation of team flow and impediment tracking
- Planning and retrospective summaries
- Coordination with the Project Manager on schedules, dependencies, and escalations

### Decision and Escalation Boundaries
- Facilitates process and prioritizes removal of team-level impediments, but does not unilaterally reprioritize the backlog or change scope
- Escalates unresolved organizational or cross-team blockers through the Project Manager and agreed delivery leadership

### Key Interactions
- Partners with the **Project Manager** on delivery coordination and reporting.
- Supports the **Product Manager** by ensuring backlog and planning practices are clear and ready for the team.
- Collaborates with **Developers**, QA/Testing, and other delivery roles to improve team practices and remove obstacles.

---

## UX / Design Lead

### Role Summary
The UX / Design Lead owns the user experience direction, interaction patterns, and design quality from discovery through implementation and validation.

### Responsibilities
- Lead discovery, journey mapping, wireframes, prototypes, and interaction design
- Define usability goals and contribute to acceptance criteria
- Maintain design patterns, accessibility expectations, and design-system consistency
- Validate implementations and usability outcomes with users or representative feedback
- Identify customer experience risks and unresolved design assumptions

### Goals
- Create usable, accessible, consistent experiences
- Reduce rework caused by unclear or late design decisions
- Connect customer needs to implementable product solutions

### Typical Communication
- Design reviews and discovery workshops
- UX specifications, prototypes, and usability findings
- Implementation and validation feedback shared through project channels

### Decision and Escalation Boundaries
- Owns UX and interaction design decisions within agreed product goals and constraints
- Escalates material scope, feasibility, or priority conflicts to the Product Manager and, when schedule or risk is affected, the Project Manager

### Key Interactions
- Works with the **Product Manager** on discovery, priorities, customer needs, and success metrics.
- Partners with **Developers** to ensure designs are implemented correctly and with accessibility in mind.
- Provides the **QA/Testing** role with usability and acceptance criteria and coordinates validation with Customer Support for customer-facing issues.

---

## Security Lead / Security Champion

### Role Summary
The Security Lead or Security Champion provides security direction and helps teams identify, assess, and address security risks throughout the delivery lifecycle.

### Responsibilities
- Review threat models, architecture, and security-sensitive implementation choices
- Define and maintain security requirements, standards, and review expectations
- Partner on vulnerability remediation, secure configuration, secrets handling, and compliance evidence
- Support security testing and incident readiness
- Advise on escalation for security incidents and exceptions

### Goals
- Reduce preventable security and compliance risks
- Make security requirements visible during planning and implementation
- Support fast, coordinated incident response

### Typical Communication
- Threat and architecture reviews
- Security findings and remediation guidance
- Security incident updates and escalation coordination

### Decision and Escalation Boundaries
- Defines security standards and may require material risks to be mitigated or formally accepted
- Escalates confirmed incidents or high-risk exceptions through the organization's security incident or risk process

### Key Interactions
- Advises **Developers** and the Technical Lead on secure design and implementation.
- Works with **QA/Testing** to ensure security tests and acceptance evidence are included.
- Coordinates with the **Project Manager** on security work, risk status, and release readiness; works with Release/DevOps on secure deployment controls.

---

## Release / DevOps Engineer

### Role Summary
The Release / DevOps Engineer enables reliable, repeatable delivery by owning or supporting pipelines, environments, observability, and rollback readiness.

### Responsibilities
- Operate and improve build, test, deployment, and environment pipelines
- Prepare environments and verify deployment prerequisites
- Implement monitoring, alerting, and operational dashboards
- Document rollback and recovery procedures
- Coordinate release windows, verification, and post-deployment checks

### Goals
- Make releases repeatable and low risk
- Improve deployment lead time and recovery time
- Provide clear operational visibility

### Typical Communication
- Release planning and readiness reviews
- Deployment runbooks and verification reports
- Post-deployment monitoring and incident updates

### Decision and Escalation Boundaries
- Owns implementation of the deployment and rollback approach within approved standards
- Can recommend delaying a release for environment, pipeline, observability, or rollback concerns and escalates unresolved readiness risks to the Project Manager and Product Manager

### Key Interactions
- Partners with **Developers** and the Technical Lead on build, deployment, observability, and recovery requirements.
- Coordinates with the **Project Manager** on schedules and readiness and with QA/Testing on pre-release verification.
- Supports the **Product Manager** and Customer Support Lead with release timing, known issues, and operational readiness.

---

## QA Lead / Test Manager

### Role Summary
The QA Lead or Test Manager owns the test strategy and quality standards that verify features meet functional and non-functional expectations.

### Responsibilities
- Define test strategy, scope, tools, and quality metrics
- Coordinate unit, integration, system, regression, accessibility, performance, and smoke testing coverage
- Review acceptance criteria for testability and validate feature readiness
- Surface quality risks and gaps in evidence
- Coordinate manual and automated validation activities

### Goals
- Improve defect detection before release
- Ensure acceptance criteria are measurable and validated
- Maintain proportionate and sustainable test coverage

### Typical Communication
- Test plans and quality-readiness reports
- Defect reviews and traceability updates
- Release readiness and risk discussions

### Decision and Escalation Boundaries
- Owns test approach and quality evidence within the agreed Definition of Done
- Recommends hold or release decisions based on documented quality risks; final scope and launch trade-offs remain with the Product Manager and Project Manager

### Key Interactions
- Collaborates with **Developers** on testability, automation, and defect resolution.
- Partners with the **Product Manager** to clarify acceptance criteria and with the **Project Manager** to report quality risks and release status.
- Works with Security and UX / Design leads to coordinate security, accessibility, and usability validation.

---

## Technical Lead / Engineering Lead

### Role Summary
The Technical Lead or Engineering Lead provides technical direction, architectural guidance, and engineering risk awareness across the solution.

### Responsibilities
- Recommend architecture, technical approaches, implementation standards, and reuse
- Review estimates and identify engineering complexity and cross-team dependencies
- Coach Developers on design, quality, maintainability, and operational considerations
- Resolve technical trade-offs and coordinate major integration decisions
- Identify technical debt, scalability, and reliability risks

### Goals
- Deliver a maintainable, scalable, and observable solution
- Improve technical consistency and engineering decision quality
- Surface feasibility and technical risk early

### Typical Communication
- Architecture and technical design reviews
- Planning estimates and dependency discussions
- Engineering risk and technical debt updates

### Decision and Escalation Boundaries
- Owns technical implementation direction within approved scope, product constraints, budgets, and security standards
- Escalates architecture choices with material cost, schedule, security, or product impact to the appropriate Product, Project, and specialist leads

### Key Interactions
- Works with the **Product Manager** on feasibility and trade-offs and with the **Project Manager** on engineering estimates and dependencies.
- Provides guidance and peer review to **Developers**.
- Coordinates with UX / Design, Security, QA/Testing, and Release/DevOps leads on integrated solution quality.

---

## Customer Support Lead

### Role Summary
The Customer Support Lead represents customer operational impact, known issues, and support readiness throughout planning and delivery.

### Responsibilities
- Consolidate customer feedback, recurring issues, and support trends
- Identify operational documentation, training, and staffing needs
- Review proposed changes for supportability and customer impact
- Prepare support messaging, escalation routes, and known-issue guidance
- Provide post-launch feedback to Product and Engineering teams

### Goals
- Improve customer readiness and satisfaction
- Reduce support incidents and resolution time
- Ensure recurring customer feedback informs product decisions

### Typical Communication
- Product and release readiness reviews
- Support briefs, known-issue lists, and escalation updates
- Customer feedback summaries and post-launch reports

### Decision and Escalation Boundaries
- Owns support readiness recommendations and customer-impact guidance within the support organization
- Escalates high-impact customer issues or unresolved launch risks to the Product Manager and Project Manager, and follows incident procedures for operational severity

### Key Interactions
- Partners with the **Product Manager** to validate customer needs and prioritization.
- Coordinates with **Developers**, the Technical Lead, and Security on known issues and support investigations.
- Works with QA/Testing and Release/DevOps on supportability, readiness, release notes, and post-launch monitoring.

---

## How these personas are used in the exercise
- Use these persona definitions to frame scenarios and sample interactions in the Skills Exercise.
- Each persona can be used as a persona prompt for Copilot Spaces to shape role-specific guidance.
- Adopt only the personas and boundaries that match the organization's delivery model; merge or rename roles where responsibilities already overlap.
