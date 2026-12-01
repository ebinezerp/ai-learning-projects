# Project 3 — Meeting Statement Classification and Evaluation

## Purpose

Learn reliable multi-label classification and objective LLM evaluation before adding more complex agent capabilities.

The executable Spring Boot code belongs in the shared `practice-projects` application. This folder holds Project 3 learning context, annotation guidance, decisions, and evaluation results.

## Current Status

Milestone 1 is active. The current gold dataset has 16 examples drawn from engineering, restaurant, and marketing meetings. It already exposes important boundary problems, including action versus decision, confirmed versus possible deferral, compound deliverables, multiple owners, and taxonomy overlap.

## Current Artifacts

- Dataset: `../practice-projects/src/test/resources/classification/gold-statements-v1.json`
- Practice source notes: `../practice-projects/src/test/resources/classification/source-notes/`
- Annotation guidelines: not yet frozen; the learner will create a minimal draft before annotating the new notes.

## Tutor Workflow

1. The learner selects and annotates a source statement.
2. The assistant identifies questionable boundaries without immediately supplying the final label.
3. The learner adjudicates the example.
4. The assistant validates the decision and explains the reusable principle.
5. Reusable principles are added to the annotation guidelines.

The assistant may generate scaffolding and repetitive artifacts after the learner has demonstrated the relevant judgment skill.

## Immediate Next Step

Write the minimal annotation-guidelines draft, then manually annotate 5–10 examples from `product-launch-readiness-meeting.txt`.

